package dgsi.sgdac.repository;

import dgsi.sgdac.model.HistoriqueValidation;
import dgsi.sgdac.model.Demande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HistoriqueValidationRepository extends JpaRepository<HistoriqueValidation, Long> {
    List<HistoriqueValidation> findByDemandeOrderByDateActionAsc(Demande demande);
}
