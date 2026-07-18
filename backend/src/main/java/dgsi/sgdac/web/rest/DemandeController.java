package dgsi.sgdac.web.rest;

import dgsi.sgdac.dto.DemandeDTO;
import dgsi.sgdac.dto.HistoriqueValidationDTO;
import dgsi.sgdac.dto.ValidationDTO;
import dgsi.sgdac.model.StatutDemande;
import dgsi.sgdac.model.TypeDemande;
import dgsi.sgdac.service.DemandeService;
import dgsi.sgdac.service.WorkflowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demandes")
public class DemandeController {

    private final DemandeService demandeService;
    private final WorkflowService workflowService;

    public DemandeController(DemandeService demandeService, WorkflowService workflowService) {
        this.demandeService = demandeService;
        this.workflowService = workflowService;
    }

    @PostMapping
    public ResponseEntity<DemandeDTO> creerDemande(@Valid @RequestBody DemandeDTO dto, Authentication authentication) {
        return ResponseEntity.ok(demandeService.creerDemande(dto, authentication.getName()));
    }

    @GetMapping("/mes-demandes")
    public ResponseEntity<List<DemandeDTO>> getMesDemandes(Authentication authentication) {
        return ResponseEntity.ok(demandeService.getMesDemandes(authentication.getName()));
    }

    @GetMapping("/mes-demandes/type/{type}")
    public ResponseEntity<List<DemandeDTO>> getMesDemandesParType(Authentication authentication,
                                                                   @PathVariable String type) {
        return ResponseEntity.ok(demandeService.getMesDemandesParType(authentication.getName(),
                TypeDemande.valueOf(type)));
    }

    @GetMapping("/mes-demandes/statut/{statut}")
    public ResponseEntity<List<DemandeDTO>> getMesDemandesParStatut(Authentication authentication,
                                                                     @PathVariable String statut) {
        return ResponseEntity.ok(demandeService.getMesDemandesParStatut(authentication.getName(),
                StatutDemande.valueOf(statut)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DemandeDTO> getDemandeById(@PathVariable Long id) {
        return ResponseEntity.ok(demandeService.getDemandeById(id));
    }

    @GetMapping("/identifiant/{identifiant}")
    public ResponseEntity<DemandeDTO> getDemandeByIdentifiant(@PathVariable String identifiant) {
        return ResponseEntity.ok(demandeService.getDemandeByIdentifiant(identifiant));
    }

    @GetMapping("/{id}/historique")
    public ResponseEntity<List<HistoriqueValidationDTO>> getHistorique(@PathVariable Long id) {
        return ResponseEntity.ok(demandeService.getHistorique(id));
    }

    @GetMapping("/en-attente")
    public ResponseEntity<List<DemandeDTO>> getDemandesEnAttente(Authentication authentication) {
        return ResponseEntity.ok(workflowService.getDemandesEnAttente(authentication.getName()));
    }

    @GetMapping("/recues")
    public ResponseEntity<List<DemandeDTO>> getDemandesRecues(Authentication authentication) {
        return ResponseEntity.ok(demandeService.getDemandesRecues(authentication.getName()));
    }

    @PostMapping("/{id}/valider")
    public ResponseEntity<DemandeDTO> validerDemande(@PathVariable Long id,
                                                     @Valid @RequestBody ValidationDTO dto,
                                                     Authentication authentication) {
        return ResponseEntity.ok(workflowService.validerDemande(id, dto, authentication.getName()));
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(Authentication authentication) {
        return ResponseEntity.ok(workflowService.getDashboardStats(authentication.getName(), null));
    }

    @GetMapping("/toutes")
    public ResponseEntity<List<DemandeDTO>> getToutesLesDemandes() {
        return ResponseEntity.ok(demandeService.getToutesLesDemandes());
    }
}
