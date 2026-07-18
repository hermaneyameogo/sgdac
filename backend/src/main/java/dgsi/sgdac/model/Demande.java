package dgsi.sgdac.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "demandes")
public class Demande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String identifiant;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeDemande typeDemande;

    @Column(nullable = false)
    private int nombreJours;

    @Column(nullable = false)
    private LocalDate dateDebut;

    @Column(nullable = false)
    private LocalDate dateFin;

    @Column(columnDefinition = "TEXT")
    private String motif;

    @Column(name = "zone_jouissance")
    private String zoneJouissance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutDemande statutDemandeur = StatutDemande.SOUMISE;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutDemande statutValidateur = StatutDemande.SOUMISE;

    @Column(nullable = false)
    private int etapeCourante = 1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "demandeur_id", nullable = false)
    private Utilisateur demandeur;

    @Column(nullable = false)
    private LocalDateTime dateSoumission = LocalDateTime.now();

    public Demande() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIdentifiant() { return identifiant; }
    public void setIdentifiant(String identifiant) { this.identifiant = identifiant; }

    public TypeDemande getTypeDemande() { return typeDemande; }
    public void setTypeDemande(TypeDemande typeDemande) { this.typeDemande = typeDemande; }

    public int getNombreJours() { return nombreJours; }
    public void setNombreJours(int nombreJours) { this.nombreJours = nombreJours; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getZoneJouissance() { return zoneJouissance; }
    public void setZoneJouissance(String zoneJouissance) { this.zoneJouissance = zoneJouissance; }

    public StatutDemande getStatutDemandeur() { return statutDemandeur; }
    public void setStatutDemandeur(StatutDemande statutDemandeur) { this.statutDemandeur = statutDemandeur; }

    public StatutDemande getStatutValidateur() { return statutValidateur; }
    public void setStatutValidateur(StatutDemande statutValidateur) { this.statutValidateur = statutValidateur; }

    public int getEtapeCourante() { return etapeCourante; }
    public void setEtapeCourante(int etapeCourante) { this.etapeCourante = etapeCourante; }

    public Utilisateur getDemandeur() { return demandeur; }
    public void setDemandeur(Utilisateur demandeur) { this.demandeur = demandeur; }

    public LocalDateTime getDateSoumission() { return dateSoumission; }
    public void setDateSoumission(LocalDateTime dateSoumission) { this.dateSoumission = dateSoumission; }
}
