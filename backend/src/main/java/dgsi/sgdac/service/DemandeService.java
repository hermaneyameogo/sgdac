package dgsi.sgdac.service;

import dgsi.sgdac.dto.DemandeDTO;
import dgsi.sgdac.dto.HistoriqueValidationDTO;
import dgsi.sgdac.model.*;
import dgsi.sgdac.repository.DemandeRepository;
import dgsi.sgdac.repository.HistoriqueValidationRepository;
import dgsi.sgdac.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DemandeService {

    private final DemandeRepository demandeRepository;
    private final HistoriqueValidationRepository historiqueRepository;
    private final UtilisateurRepository utilisateurRepository;

    public DemandeService(DemandeRepository demandeRepository, HistoriqueValidationRepository historiqueRepository,
                           UtilisateurRepository utilisateurRepository) {
        this.demandeRepository = demandeRepository;
        this.historiqueRepository = historiqueRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public DemandeDTO creerDemande(DemandeDTO dto, String emailUtilisateur) {
        Utilisateur demandeur = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        TypeDemande type = TypeDemande.valueOf(dto.getTypeDemande());

        if (type == TypeDemande.AA && dto.getNombreJours() > 3) {
            throw new RuntimeException("Une autorisation d'absence ne peut pas dépasser 3 jours");
        }
        if (type == TypeDemande.CG && dto.getNombreJours() > 30) {
            throw new RuntimeException("Une demande de congés ne peut pas dépasser 30 jours");
        }
        if (dto.getDateDebut().isBefore(LocalDate.now())) {
            throw new RuntimeException("La date de début ne peut pas être dans le passé");
        }
        if (dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new RuntimeException("La date de fin ne peut pas être antérieure à la date de début");
        }

        Demande demande = new Demande();
        demande.setIdentifiant(genererIdentifiant(type));
        demande.setTypeDemande(type);
        demande.setNombreJours(dto.getNombreJours());
        demande.setDateDebut(dto.getDateDebut());
        demande.setDateFin(dto.getDateFin());
        demande.setMotif(dto.getMotif());
        demande.setZoneJouissance(dto.getZoneJouissance());
        demande.setStatutDemandeur(StatutDemande.SOUMISE);
        demande.setStatutValidateur(StatutDemande.SOUMISE);
        demande.setEtapeCourante(1);
        demande.setDemandeur(demandeur);
        demande.setDateSoumission(LocalDateTime.now());

        return toDTO(demandeRepository.save(demande));
    }

    public List<DemandeDTO> getMesDemandes(String emailUtilisateur) {
        Utilisateur user = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return demandeRepository.findAllByDemandeur(user.getId()).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<DemandeDTO> getMesDemandesParType(String emailUtilisateur, TypeDemande type) {
        Utilisateur user = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return demandeRepository.findAllByDemandeurAndType(user.getId(), type).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<DemandeDTO> getMesDemandesParStatut(String emailUtilisateur, StatutDemande statut) {
        Utilisateur user = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return demandeRepository.findByDemandeurAndStatutValidateur(user.getId(), statut).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public DemandeDTO getDemandeById(Long id) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));
        return toDTO(demande);
    }

    public DemandeDTO getDemandeByIdentifiant(String identifiant) {
        Demande demande = demandeRepository.findByIdentifiant(identifiant)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));
        return toDTO(demande);
    }

    public List<HistoriqueValidationDTO> getHistorique(Long demandeId) {
        Demande demande = demandeRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));
        return historiqueRepository.findByDemandeOrderByDateActionAsc(demande).stream()
                .map(this::toHistoriqueDTO)
                .collect(Collectors.toList());
    }

    public Demande getDemandeEntityById(Long id) {
        return demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande non trouvée"));
    }

    public void sauvegarderDemande(Demande demande) {
        demandeRepository.save(demande);
    }

    public void sauvegarderHistorique(HistoriqueValidation historique) {
        historiqueRepository.save(historique);
    }

    public List<DemandeDTO> getToutesLesDemandes() {
        return demandeRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<DemandeDTO> getDemandesRecues(String emailUtilisateur) {
        Utilisateur user = utilisateurRepository.findByEmail(emailUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        List<Demande> fromHistorique = historiqueRepository.findDemandesByValidateurId(user.getId());

        return fromHistorique.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private String genererIdentifiant(TypeDemande type) {
        String prefixe = type == TypeDemande.AA ? "AA" : "CG";
        String annee = String.valueOf(Year.now().getValue());
        String pattern = prefixe + "-" + annee + "-%";
        long maxNum = demandeRepository.maxNumeroByIdentifiantLike(pattern);
        long numero = maxNum + 1;
        return String.format("%s-%s-%05d", prefixe, annee, numero);
    }

    private DemandeDTO toDTO(Demande d) {
        DemandeDTO dto = new DemandeDTO();
        dto.setId(d.getId());
        dto.setIdentifiant(d.getIdentifiant());
        dto.setTypeDemande(d.getTypeDemande().name());
        dto.setNombreJours(d.getNombreJours());
        dto.setDateDebut(d.getDateDebut());
        dto.setDateFin(d.getDateFin());
        dto.setMotif(d.getMotif());
        dto.setZoneJouissance(d.getZoneJouissance());
        dto.setStatutDemandeur(d.getStatutDemandeur().name());
        dto.setStatutValidateur(d.getStatutValidateur().name());
        dto.setEtapeCourante(d.getEtapeCourante());
        dto.setDateSoumission(d.getDateSoumission().toString());
        if (d.getDemandeur() != null) {
            dto.setDemandeurId(d.getDemandeur().getId());
            dto.setDemandeurNom(d.getDemandeur().getNom());
            dto.setDemandeurPrenom(d.getDemandeur().getPrenom());
            dto.setDemandeurMatricule(d.getDemandeur().getMatricule());
            dto.setDemandeurEmail(d.getDemandeur().getEmail());
            dto.setDemandeurRole(d.getDemandeur().getRole().name());
            if (d.getDemandeur().getDirection() != null) {
                dto.setDemandeurDirection(d.getDemandeur().getDirection().getNom());
            }
            if (d.getDemandeur().getService() != null) {
                dto.setDemandeurService(d.getDemandeur().getService().getNom());
            }
        }
        return dto;
    }

    private HistoriqueValidationDTO toHistoriqueDTO(HistoriqueValidation h) {
        HistoriqueValidationDTO dto = new HistoriqueValidationDTO();
        dto.setId(h.getId());
        dto.setAction(h.getAction().name());
        dto.setCommentaire(h.getCommentaire());
        dto.setEtape(h.getEtape());
        dto.setDateAction(h.getDateAction().toString());
        if (h.getValidateur() != null) {
            dto.setValidateurNom(h.getValidateur().getNom());
            dto.setValidateurPrenom(h.getValidateur().getPrenom());
            dto.setValidateurRole(h.getValidateur().getRole().name());
        }
        return dto;
    }
}
