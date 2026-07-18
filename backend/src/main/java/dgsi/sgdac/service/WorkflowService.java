package dgsi.sgdac.service;

import dgsi.sgdac.dto.DemandeDTO;
import dgsi.sgdac.dto.DashboardStatsDTO;
import dgsi.sgdac.dto.ValidationDTO;
import dgsi.sgdac.model.*;
import dgsi.sgdac.repository.DemandeRepository;
import dgsi.sgdac.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkflowService {

    private final DemandeService demandeService;
    private final DemandeRepository demandeRepository;
    private final UtilisateurRepository utilisateurRepository;

    public WorkflowService(DemandeService demandeService, DemandeRepository demandeRepository,
                           UtilisateurRepository utilisateurRepository) {
        this.demandeService = demandeService;
        this.demandeRepository = demandeRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public DemandeDTO validerDemande(Long demandeId, ValidationDTO validationDTO, String emailValidateur) {
        Utilisateur validateur = utilisateurRepository.findByEmail(emailValidateur)
                .orElseThrow(() -> new RuntimeException("Validateur non trouvé"));

        Demande demande = demandeService.getDemandeEntityById(demandeId);

        if (demande.getStatutDemandeur() == StatutDemande.ACCEPTEE ||
            demande.getStatutDemandeur() == StatutDemande.REJETEE) {
            throw new RuntimeException("Cette demande a déjà été traitée");
        }

        List<String> chain = getWorkflowChain(demande, validateur);
        int currentStep = demande.getEtapeCourante();

        if (currentStep > chain.size()) {
            throw new RuntimeException("Aucune étape de validation en attente");
        }

        String expectedRole = chain.get(currentStep - 1);
        if (!validateur.getRole().name().equals(expectedRole)) {
            throw new RuntimeException("Vous n'êtes pas autorisé à valider cette demande à cette étape");
        }

        boolean isAccepted = "ACCEPTER".equals(validationDTO.getAction());
        StatutDemande newStatut = isAccepted ? StatutDemande.ACCEPTEE : StatutDemande.REJETEE;

        demande.setStatutValidateur(newStatut);
        if (isAccepted) {
            if (currentStep < chain.size()) {
                demande.setStatutDemandeur(StatutDemande.EN_COURS);
                demande.setEtapeCourante(currentStep + 1);
            } else {
                demande.setStatutDemandeur(StatutDemande.ACCEPTEE);
            }
        } else {
            demande.setStatutDemandeur(StatutDemande.REJETEE);
        }

        demandeService.sauvegarderDemande(demande);

        HistoriqueValidation historique = new HistoriqueValidation();
        historique.setDemande(demande);
        historique.setValidateur(validateur);
        historique.setAction(isAccepted ? ActionValidation.ACCEPTER : ActionValidation.REJETER);
        historique.setCommentaire(validationDTO.getCommentaire());
        historique.setEtape(currentStep);
        historique.setDateAction(LocalDateTime.now());
        demandeService.sauvegarderHistorique(historique);

        return demandeService.getDemandeById(demandeId);
    }

    public List<DemandeDTO> getDemandesEnAttente(String emailValidateur) {
        Utilisateur validateur = utilisateurRepository.findByEmail(emailValidateur)
                .orElseThrow(() -> new RuntimeException("Validateur non trouvé"));

        List<Demande> allPending = demandeRepository.findByStatutDemandeurInOrderByDateSoumissionDesc(
                List.of(StatutDemande.SOUMISE, StatutDemande.EN_COURS));

        return allPending.stream()
                .filter(d -> {
                    List<String> chain = getWorkflowChain(d, validateur);
                    int step = d.getEtapeCourante();
                    if (step > chain.size()) return false;
                    return chain.get(step - 1).equals(validateur.getRole().name());
                })
                .map(d -> demandeService.getDemandeById(d.getId()))
                .collect(Collectors.toList());
    }

    public DashboardStatsDTO getDashboardStats(String emailUtilisateur, String role) {
        Utilisateur user = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        DashboardStatsDTO stats = new DashboardStatsDTO();

        List<Demande> demandes;
        if (user.getRole() == Role.ADMIN) {
            demandes = demandeRepository.findAll();
        } else {
            demandes = new ArrayList<>(demandeService.getMesDemandes(emailUtilisateur).stream()
                    .map(d -> demandeService.getDemandeEntityById(d.getId()))
                    .collect(Collectors.toList()));
            demandes.addAll(getDemandesEnAttente(emailUtilisateur).stream()
                    .map(d -> demandeService.getDemandeEntityById(d.getId()))
                    .collect(Collectors.toList()));
        }

        stats.setTotalDemandes(demandes.size());
        stats.setDemandesSoumises(demandes.stream().filter(d -> d.getStatutDemandeur() == StatutDemande.SOUMISE).count());
        stats.setDemandesEnCours(demandes.stream().filter(d -> d.getStatutDemandeur() == StatutDemande.EN_COURS).count());
        stats.setDemandesAcceptees(demandes.stream().filter(d -> d.getStatutDemandeur() == StatutDemande.ACCEPTEE).count());
        stats.setDemandesRejetees(demandes.stream().filter(d -> d.getStatutDemandeur() == StatutDemande.REJETEE).count());
        stats.setDemandesAA(demandes.stream().filter(d -> d.getTypeDemande() == TypeDemande.AA).count());
        stats.setDemandesCG(demandes.stream().filter(d -> d.getTypeDemande() == TypeDemande.CG).count());
        stats.setDemandesEnAttenteValidation(getDemandesEnAttente(emailUtilisateur).size());

        return stats;
    }

    private List<String> getWorkflowChain(Demande demande, Utilisateur validateur) {
        TypeDemande type = demande.getTypeDemande();
        Utilisateur demandeur = demande.getDemandeur();
        Role demandeurRole = demandeur.getRole();

        boolean isEntiteDG = isEntiteDG(demandeur);
        boolean isStructureAppui = !isEntiteDG && isStructureAppui(demandeur);

        if (type == TypeDemande.AA) {
            return getWorkflowAA(demandeurRole, isEntiteDG, isStructureAppui);
        } else {
            return getWorkflowCG(demandeurRole, isEntiteDG, isStructureAppui);
        }
    }

    private boolean isEntiteDG(Utilisateur user) {
        if (user.getDirection() == null) return false;
        String dirAbbr = user.getDirection().getAbbreviation();
        return "DG".equals(dirAbbr);
    }

    private boolean isStructureAppui(Utilisateur user) {
        if (user.getDirection() == null) return false;
        String dirAbbr = user.getDirection().getAbbreviation();
        return "SA".equals(dirAbbr);
    }

    private List<String> getWorkflowAA(Role role, boolean isEntiteDG, boolean isStructureAppui) {
        List<String> chain = new ArrayList<>();

        if (isEntiteDG) {
            chain.add("DIRECTEUR_GENERAL");
        } else if (isStructureAppui) {
            if (role == Role.AGENT) {
                chain.add("CHEF_SERVICE");
                chain.add("DIRECTEUR_GENERAL");
            } else if (role == Role.CHEF_SERVICE) {
                chain.add("DIRECTEUR_GENERAL");
            }
        } else {
            if (role == Role.AGENT) {
                chain.add("CHEF_SERVICE");
                chain.add("SRH");
                chain.add("DIRECTEUR");
            } else if (role == Role.CHEF_SERVICE) {
                chain.add("SRH");
                chain.add("DIRECTEUR");
            } else if (role == Role.DIRECTEUR) {
                chain.add("DIRECTEUR_GENERAL");
            }
        }
        return chain;
    }

    private List<String> getWorkflowCG(Role role, boolean isEntiteDG, boolean isStructureAppui) {
        List<String> chain = new ArrayList<>();

        if (isEntiteDG) {
            chain.add("DIRECTEUR_GENERAL");
            chain.add("DRH");
            chain.add("SG");
            chain.add("MINISTRE");
        } else if (isStructureAppui) {
            chain.add("DIRECTEUR_GENERAL");
            chain.add("DRH");
            chain.add("SG");
            chain.add("MINISTRE");
        } else {
            if (role == Role.AGENT || role == Role.CHEF_SERVICE) {
                chain.add("DIRECTEUR");
                chain.add("DIRECTEUR_GENERAL");
                chain.add("DRH");
                chain.add("SG");
                chain.add("MINISTRE");
            } else if (role == Role.DIRECTEUR) {
                chain.add("DIRECTEUR_GENERAL");
                chain.add("DRH");
                chain.add("SG");
                chain.add("MINISTRE");
            }
        }
        return chain;
    }

}
