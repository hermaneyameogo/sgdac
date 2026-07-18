package dgsi.sgdac.service;

import dgsi.sgdac.dto.DirectionDTO;
import dgsi.sgdac.dto.ServiceDTO;
import dgsi.sgdac.model.Direction;
import dgsi.sgdac.model.ServiceEntity;
import dgsi.sgdac.repository.DirectionRepository;
import dgsi.sgdac.repository.ServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DirectionService {

    private final DirectionRepository directionRepository;
    private final ServiceRepository serviceRepository;

    public DirectionService(DirectionRepository directionRepository, ServiceRepository serviceRepository) {
        this.directionRepository = directionRepository;
        this.serviceRepository = serviceRepository;
    }

    public List<DirectionDTO> findAllDirections() {
        return directionRepository.findAll().stream()
                .map(this::toDirectionDTO)
                .collect(Collectors.toList());
    }

    public DirectionDTO createDirection(DirectionDTO dto) {
        Direction dir = new Direction(dto.getNom(), dto.getAbbreviation(), dto.isEstDirection());
        return toDirectionDTO(directionRepository.save(dir));
    }

    public DirectionDTO updateDirection(Long id, DirectionDTO dto) {
        Direction dir = directionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Direction non trouvée"));
        dir.setNom(dto.getNom());
        dir.setAbbreviation(dto.getAbbreviation());
        dir.setEstDirection(dto.isEstDirection());
        return toDirectionDTO(directionRepository.save(dir));
    }

    public void deleteDirection(Long id) {
        directionRepository.deleteById(id);
    }

    public List<ServiceDTO> findAllServices() {
        return serviceRepository.findAll().stream()
                .map(this::toServiceDTO)
                .collect(Collectors.toList());
    }

    public List<ServiceDTO> findServicesByDirection(Long directionId) {
        return serviceRepository.findAll().stream()
                .filter(s -> s.getDirection() != null && s.getDirection().getId().equals(directionId))
                .map(this::toServiceDTO)
                .collect(Collectors.toList());
    }

    public ServiceDTO createService(ServiceDTO dto) {
        ServiceEntity svc = new ServiceEntity(dto.getNom(), dto.getAbbreviation(), null);
        if (dto.getDirectionId() != null) {
            Direction dir = directionRepository.findById(dto.getDirectionId())
                    .orElseThrow(() -> new RuntimeException("Direction non trouvée"));
            svc.setDirection(dir);
        }
        return toServiceDTO(serviceRepository.save(svc));
    }

    public ServiceDTO updateService(Long id, ServiceDTO dto) {
        ServiceEntity svc = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service non trouvé"));
        svc.setNom(dto.getNom());
        svc.setAbbreviation(dto.getAbbreviation());
        if (dto.getDirectionId() != null) {
            Direction dir = directionRepository.findById(dto.getDirectionId())
                    .orElseThrow(() -> new RuntimeException("Direction non trouvée"));
            svc.setDirection(dir);
        } else {
            svc.setDirection(null);
        }
        return toServiceDTO(serviceRepository.save(svc));
    }

    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }

    private DirectionDTO toDirectionDTO(Direction dir) {
        DirectionDTO dto = new DirectionDTO();
        dto.setId(dir.getId());
        dto.setNom(dir.getNom());
        dto.setAbbreviation(dir.getAbbreviation());
        dto.setEstDirection(dir.isEstDirection());
        return dto;
    }

    private ServiceDTO toServiceDTO(ServiceEntity svc) {
        ServiceDTO dto = new ServiceDTO();
        dto.setId(svc.getId());
        dto.setNom(svc.getNom());
        dto.setAbbreviation(svc.getAbbreviation());
        if (svc.getDirection() != null) {
            dto.setDirectionId(svc.getDirection().getId());
            dto.setDirectionNom(svc.getDirection().getNom());
        }
        return dto;
    }
}
