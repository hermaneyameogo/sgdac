package dgsi.sgdac.web.rest;

import dgsi.sgdac.dto.LoginRequest;
import dgsi.sgdac.dto.LoginResponse;
import dgsi.sgdac.dto.PasswordDTO;
import dgsi.sgdac.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/changer-mot-de-passe")
    public ResponseEntity<Map<String, String>> changerMotDePasse(Authentication authentication,
                                                                  @Valid @RequestBody PasswordDTO passwordDTO) {
        authService.changerMotDePasse(authentication.getName(), passwordDTO);
        return ResponseEntity.ok(Map.of("message", "Mot de passe modifié avec succès"));
    }

    @GetMapping("/me")
    public ResponseEntity<LoginResponse> getCurrentUser(Authentication authentication) {
        LoginResponse response = authService.login(new LoginRequest());
        return ResponseEntity.ok(new LoginResponse(null, null, authentication.getName(), null, null, null));
    }
}
