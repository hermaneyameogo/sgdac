package dgsi.sgdac.dto;

import jakarta.validation.constraints.NotBlank;

public class DirectionDTO {

    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "L'abréviation est obligatoire")
    private String abbreviation;

    private boolean estDirection;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getAbbreviation() { return abbreviation; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }
    public boolean isEstDirection() { return estDirection; }
    public void setEstDirection(boolean estDirection) { this.estDirection = estDirection; }
}
