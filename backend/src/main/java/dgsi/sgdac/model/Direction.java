package dgsi.sgdac.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "directions")
public class Direction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nom;

    @Column(nullable = false)
    private String abbreviation;

    @Column(nullable = false)
    private boolean estDirection = true;

    @OneToMany(mappedBy = "direction", cascade = CascadeType.ALL)
    private List<ServiceEntity> services = new ArrayList<>();

    public Direction() {}

    public Direction(String nom, String abbreviation, boolean estDirection) {
        this.nom = nom;
        this.abbreviation = abbreviation;
        this.estDirection = estDirection;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAbbreviation() { return abbreviation; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }

    public boolean isEstDirection() { return estDirection; }
    public void setEstDirection(boolean estDirection) { this.estDirection = estDirection; }

    public List<ServiceEntity> getServices() { return services; }
    public void setServices(List<ServiceEntity> services) { this.services = services; }
}
