package dgsi.sgdac.web.rest;

import dgsi.sgdac.dto.DirectionDTO;
import dgsi.sgdac.dto.ServiceDTO;
import dgsi.sgdac.service.DirectionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/organigramme")
public class DirectionController {

    private final DirectionService directionService;

    public DirectionController(DirectionService directionService) {
        this.directionService = directionService;
    }

    @GetMapping("/directions")
    public ResponseEntity<List<DirectionDTO>> findAllDirections() {
        return ResponseEntity.ok(directionService.findAllDirections());
    }

    @PostMapping("/directions")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DirectionDTO> createDirection(@Valid @RequestBody DirectionDTO dto) {
        return ResponseEntity.ok(directionService.createDirection(dto));
    }

    @PutMapping("/directions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DirectionDTO> updateDirection(@PathVariable Long id, @Valid @RequestBody DirectionDTO dto) {
        return ResponseEntity.ok(directionService.updateDirection(id, dto));
    }

    @DeleteMapping("/directions/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> deleteDirection(@PathVariable Long id) {
        directionService.deleteDirection(id);
        return ResponseEntity.ok(Map.of("message", "Direction supprimée avec succès"));
    }

    @GetMapping("/services")
    public ResponseEntity<List<ServiceDTO>> findAllServices() {
        return ResponseEntity.ok(directionService.findAllServices());
    }

    @GetMapping("/directions/{directionId}/services")
    public ResponseEntity<List<ServiceDTO>> findServicesByDirection(@PathVariable Long directionId) {
        return ResponseEntity.ok(directionService.findServicesByDirection(directionId));
    }

    @PostMapping("/services")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ServiceDTO> createService(@Valid @RequestBody ServiceDTO dto) {
        return ResponseEntity.ok(directionService.createService(dto));
    }

    @PutMapping("/services/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ServiceDTO> updateService(@PathVariable Long id, @Valid @RequestBody ServiceDTO dto) {
        return ResponseEntity.ok(directionService.updateService(id, dto));
    }

    @DeleteMapping("/services/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> deleteService(@PathVariable Long id) {
        directionService.deleteService(id);
        return ResponseEntity.ok(Map.of("message", "Service supprimé avec succès"));
    }
}
