package dgsi.sgdac.web.rest;

import dgsi.sgdac.dto.PasswordDTO;
import dgsi.sgdac.dto.UtilisateurDTO;
import dgsi.sgdac.service.AuthService;
import dgsi.sgdac.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;
    private final AuthService authService;

    public UtilisateurController(UtilisateurService utilisateurService, AuthService authService) {
        this.utilisateurService = utilisateurService;
        this.authService = authService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UtilisateurDTO>> findAll() {
        return ResponseEntity.ok(utilisateurService.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UtilisateurDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UtilisateurDTO> create(@Valid @RequestBody UtilisateurDTO dto) {
        return ResponseEntity.ok(utilisateurService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UtilisateurDTO> update(@PathVariable Long id, @Valid @RequestBody UtilisateurDTO dto) {
        return ResponseEntity.ok(utilisateurService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        utilisateurService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Utilisateur désactivé avec succès"));
    }

    @PostMapping("/{id}/reinitialiser-mot-de-passe")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> reinitialiserMotDePasse(@PathVariable Long id) {
        authService.reinitialiserMotDePasse(id, "password123");
        return ResponseEntity.ok(Map.of("message", "Mot de passe réinitialisé à 'password123'"));
    }

    @GetMapping("/me")
    public ResponseEntity<UtilisateurDTO> getCurrentUser(@RequestParam String email) {
        return ResponseEntity.ok(utilisateurService.findByEmail(email));
    }
}
