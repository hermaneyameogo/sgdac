package dgsi.sgdac.dto;

import jakarta.validation.constraints.NotBlank;

public class ServiceDTO {

    private Long id;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "L'abréviation est obligatoire")
    private String abbreviation;

    private Long directionId;
    private String directionNom;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getAbbreviation() { return abbreviation; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }
    public Long getDirectionId() { return directionId; }
    public void setDirectionId(Long directionId) { this.directionId = directionId; }
    public String getDirectionNom() { return directionNom; }
    public void setDirectionNom(String directionNom) { this.directionNom = directionNom; }
}
