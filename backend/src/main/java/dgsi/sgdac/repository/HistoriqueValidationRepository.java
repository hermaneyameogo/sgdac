package dgsi.sgdac.repository;

import dgsi.sgdac.model.HistoriqueValidation;
import dgsi.sgdac.model.Demande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface HistoriqueValidationRepository extends JpaRepository<HistoriqueValidation, Long> {
    List<HistoriqueValidation> findByDemandeOrderByDateActionAsc(Demande demande);

    @Query("SELECT DISTINCT hv.demande FROM HistoriqueValidation hv WHERE hv.validateur.id = :validateurId ORDER BY hv.demande.dateSoumission DESC")
    List<Demande> findDemandesByValidateurId(@Param("validateurId") Long validateurId);
}
