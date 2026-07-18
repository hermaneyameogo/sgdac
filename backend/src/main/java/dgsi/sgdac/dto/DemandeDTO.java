package dgsi.sgdac.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class DemandeDTO {

    private Long id;
    private String identifiant;

    @NotBlank(message = "Le type de demande est obligatoire")
    private String typeDemande;

    @NotNull(message = "Le nombre de jours est obligatoire")
    @Min(value = 1, message = "Le nombre de jours minimum est 1")
    private Integer nombreJours;

    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    private String motif;
    private String zoneJouissance;

    private String statutDemandeur;
    private String statutValidateur;
    private int etapeCourante;

    private Long demandeurId;
    private String demandeurNom;
    private String demandeurPrenom;
    private String demandeurMatricule;
    private String demandeurEmail;
    private String demandeurRole;
    private String demandeurDirection;
    private String demandeurService;

    private String dateSoumission;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIdentifiant() { return identifiant; }
    public void setIdentifiant(String identifiant) { this.identifiant = identifiant; }
    public String getTypeDemande() { return typeDemande; }
    public void setTypeDemande(String typeDemande) { this.typeDemande = typeDemande; }
    public Integer getNombreJours() { return nombreJours; }
    public void setNombreJours(Integer nombreJours) { this.nombreJours = nombreJours; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }
    public String getZoneJouissance() { return zoneJouissance; }
    public void setZoneJouissance(String zoneJouissance) { this.zoneJouissance = zoneJouissance; }
    public String getStatutDemandeur() { return statutDemandeur; }
    public void setStatutDemandeur(String statutDemandeur) { this.statutDemandeur = statutDemandeur; }
    public String getStatutValidateur() { return statutValidateur; }
    public void setStatutValidateur(String statutValidateur) { this.statutValidateur = statutValidateur; }
    public int getEtapeCourante() { return etapeCourante; }
    public void setEtapeCourante(int etapeCourante) { this.etapeCourante = etapeCourante; }
    public Long getDemandeurId() { return demandeurId; }
    public void setDemandeurId(Long demandeurId) { this.demandeurId = demandeurId; }
    public String getDemandeurNom() { return demandeurNom; }
    public void setDemandeurNom(String demandeurNom) { this.demandeurNom = demandeurNom; }
    public String getDemandeurPrenom() { return demandeurPrenom; }
    public void setDemandeurPrenom(String demandeurPrenom) { this.demandeurPrenom = demandeurPrenom; }
    public String getDemandeurMatricule() { return demandeurMatricule; }
    public void setDemandeurMatricule(String demandeurMatricule) { this.demandeurMatricule = demandeurMatricule; }
    public String getDemandeurEmail() { return demandeurEmail; }
    public void setDemandeurEmail(String demandeurEmail) { this.demandeurEmail = demandeurEmail; }
    public String getDemandeurRole() { return demandeurRole; }
    public void setDemandeurRole(String demandeurRole) { this.demandeurRole = demandeurRole; }
    public String getDemandeurDirection() { return demandeurDirection; }
    public void setDemandeurDirection(String demandeurDirection) { this.demandeurDirection = demandeurDirection; }
    public String getDemandeurService() { return demandeurService; }
    public void setDemandeurService(String demandeurService) { this.demandeurService = demandeurService; }
    public String getDateSoumission() { return dateSoumission; }
    public void setDateSoumission(String dateSoumission) { this.dateSoumission = dateSoumission; }
}
