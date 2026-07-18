package dgsi.sgdac.service;

import dgsi.sgdac.dto.UtilisateurDTO;
import dgsi.sgdac.model.Direction;
import dgsi.sgdac.model.Role;
import dgsi.sgdac.model.ServiceEntity;
import dgsi.sgdac.model.Utilisateur;
import dgsi.sgdac.repository.DirectionRepository;
import dgsi.sgdac.repository.ServiceRepository;
import dgsi.sgdac.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final DirectionRepository directionRepository;
    private final ServiceRepository serviceRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(UtilisateurRepository utilisateurRepository, DirectionRepository directionRepository,
                              ServiceRepository serviceRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.directionRepository = directionRepository;
        this.serviceRepository = serviceRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UtilisateurDTO> findAll() {
        return utilisateurRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public UtilisateurDTO findById(Long id) {
        Utilisateur user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return toDTO(user);
    }

    public UtilisateurDTO create(UtilisateurDTO dto) {
        if (utilisateurRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Cet email est déjà utilisé");
        }
        if (utilisateurRepository.existsByMatricule(dto.getMatricule())) {
            throw new RuntimeException("Ce matricule est déjà utilisé");
        }

        Utilisateur user = new Utilisateur();
        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setSexe(dto.getSexe());
        user.setMatricule(dto.getMatricule());
        user.setEmail(dto.getEmail());
        user.setTelephone(dto.getTelephone());
        user.setRole(Role.valueOf(dto.getRole()));
        user.setActif(dto.isActif());

        String motDePasse = dto.getMotDePasse() != null ? dto.getMotDePasse() : "password123";
        user.setMotDePasse(passwordEncoder.encode(motDePasse));

        if (dto.getDirectionId() != null) {
            Direction dir = directionRepository.findById(dto.getDirectionId())
                    .orElseThrow(() -> new RuntimeException("Direction non trouvée"));
            user.setDirection(dir);
        }
        if (dto.getServiceId() != null) {
            ServiceEntity svc = serviceRepository.findById(dto.getServiceId())
                    .orElseThrow(() -> new RuntimeException("Service non trouvé"));
            user.setService(svc);
        }

        return toDTO(utilisateurRepository.save(user));
    }

    public UtilisateurDTO update(Long id, UtilisateurDTO dto) {
        Utilisateur user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setSexe(dto.getSexe());
        user.setMatricule(dto.getMatricule());
        user.setTelephone(dto.getTelephone());
        user.setRole(Role.valueOf(dto.getRole()));
        user.setActif(dto.isActif());

        if (dto.getDirectionId() != null) {
            Direction dir = directionRepository.findById(dto.getDirectionId())
                    .orElseThrow(() -> new RuntimeException("Direction non trouvée"));
            user.setDirection(dir);
        } else {
            user.setDirection(null);
        }
        if (dto.getServiceId() != null) {
            ServiceEntity svc = serviceRepository.findById(dto.getServiceId())
                    .orElseThrow(() -> new RuntimeException("Service non trouvé"));
            user.setService(svc);
        } else {
            user.setService(null);
        }

        return toDTO(utilisateurRepository.save(user));
    }

    public void delete(Long id) {
        Utilisateur user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        user.setActif(false);
        utilisateurRepository.save(user);
    }

    public UtilisateurDTO findByEmail(String email) {
        Utilisateur user = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return toDTO(user);
    }

    public Utilisateur getUtilisateurByEmail(String email) {
        return utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }

    private UtilisateurDTO toDTO(Utilisateur user) {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(user.getId());
        dto.setNom(user.getNom());
        dto.setPrenom(user.getPrenom());
        dto.setSexe(user.getSexe());
        dto.setMatricule(user.getMatricule());
        dto.setEmail(user.getEmail());
        dto.setTelephone(user.getTelephone());
        dto.setRole(user.getRole().name());
        dto.setActif(user.isActif());
        if (user.getDirection() != null) {
            dto.setDirectionId(user.getDirection().getId());
            dto.setDirectionNom(user.getDirection().getNom());
        }
        if (user.getService() != null) {
            dto.setServiceId(user.getService().getId());
            dto.setServiceNom(user.getService().getNom());
        }
        return dto;
    }
}
