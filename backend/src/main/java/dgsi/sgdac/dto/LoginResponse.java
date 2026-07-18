package dgsi.sgdac.dto;

public class LoginResponse {

    private String token;
    private String type = "Bearer";
    private Long id;
    private String email;
    private String role;
    private String nom;
    private String prenom;

    public LoginResponse(String token, Long id, String email, String role, String nom, String prenom) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.role = role;
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getToken() { return token; }
    public String getType() { return type; }
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
}
