package dgsi.sgdac.dto;

public class DashboardStatsDTO {

    private long totalDemandes;
    private long demandesSoumises;
    private long demandesEnCours;
    private long demandesAcceptees;
    private long demandesRejetees;
    private long demandesAA;
    private long demandesCG;
    private long demandesEnAttenteValidation;

    public long getTotalDemandes() { return totalDemandes; }
    public void setTotalDemandes(long totalDemandes) { this.totalDemandes = totalDemandes; }
    public long getDemandesSoumises() { return demandesSoumises; }
    public void setDemandesSoumises(long demandesSoumises) { this.demandesSoumises = demandesSoumises; }
    public long getDemandesEnCours() { return demandesEnCours; }
    public void setDemandesEnCours(long demandesEnCours) { this.demandesEnCours = demandesEnCours; }
    public long getDemandesAcceptees() { return demandesAcceptees; }
    public void setDemandesAcceptees(long demandesAcceptees) { this.demandesAcceptees = demandesAcceptees; }
    public long getDemandesRejetees() { return demandesRejetees; }
    public void setDemandesRejetees(long demandesRejetees) { this.demandesRejetees = demandesRejetees; }
    public long getDemandesAA() { return demandesAA; }
    public void setDemandesAA(long demandesAA) { this.demandesAA = demandesAA; }
    public long getDemandesCG() { return demandesCG; }
    public void setDemandesCG(long demandesCG) { this.demandesCG = demandesCG; }
    public long getDemandesEnAttenteValidation() { return demandesEnAttenteValidation; }
    public void setDemandesEnAttenteValidation(long demandesEnAttenteValidation) { this.demandesEnAttenteValidation = demandesEnAttenteValidation; }
}
