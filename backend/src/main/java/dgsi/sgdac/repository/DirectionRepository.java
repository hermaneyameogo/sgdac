package dgsi.sgdac.repository;

import dgsi.sgdac.model.Direction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DirectionRepository extends JpaRepository<Direction, Long> {
    Optional<Direction> findByNom(String nom);
    Optional<Direction> findByAbbreviation(String abbreviation);
}
