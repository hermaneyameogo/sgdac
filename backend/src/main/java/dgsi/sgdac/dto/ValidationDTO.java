package dgsi.sgdac.dto;

import jakarta.validation.constraints.NotBlank;

public class ValidationDTO {

    @NotBlank(message = "L'action est obligatoire")
    private String action;

    private String commentaire;

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}
