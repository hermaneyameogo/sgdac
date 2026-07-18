package dgsi.sgdac.dto;

import java.time.LocalDateTime;

public class HistoriqueValidationDTO {

    private Long id;
    private String validateurNom;
    private String validateurPrenom;
    private String validateurRole;
    private String action;
    private String commentaire;
    private int etape;
    private String dateAction;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getValidateurNom() { return validateurNom; }
    public void setValidateurNom(String validateurNom) { this.validateurNom = validateurNom; }
    public String getValidateurPrenom() { return validateurPrenom; }
    public void setValidateurPrenom(String validateurPrenom) { this.validateurPrenom = validateurPrenom; }
    public String getValidateurRole() { return validateurRole; }
    public void setValidateurRole(String validateurRole) { this.validateurRole = validateurRole; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
    public int getEtape() { return etape; }
    public void setEtape(int etape) { this.etape = etape; }
    public String getDateAction() { return dateAction; }
    public void setDateAction(String dateAction) { this.dateAction = dateAction; }
}
