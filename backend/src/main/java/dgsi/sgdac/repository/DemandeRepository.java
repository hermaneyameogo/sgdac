package dgsi.sgdac.repository;

import dgsi.sgdac.model.Demande;
import dgsi.sgdac.model.StatutDemande;
import dgsi.sgdac.model.TypeDemande;
import dgsi.sgdac.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface DemandeRepository extends JpaRepository<Demande, Long> {
    Optional<Demande> findByIdentifiant(String identifiant);

    @Query(value = "SELECT COALESCE(MAX(CAST(SUBSTRING(identifiant FROM '\\d+$') AS BIGINT)), 0) FROM demandes WHERE identifiant LIKE :pattern", nativeQuery = true)
    long maxNumeroByIdentifiantLike(@Param("pattern") String pattern);
    List<Demande> findByDemandeurOrderByDateSoumissionDesc(Utilisateur demandeur);
    List<Demande> findByDemandeurAndStatutDemandeurOrderByDateSoumissionDesc(Utilisateur demandeur, StatutDemande statut);
    List<Demande> findByDemandeurAndTypeDemandeOrderByDateSoumissionDesc(Utilisateur demandeur, TypeDemande type);
    List<Demande> findByStatutValidateurOrderByDateSoumissionDesc(StatutDemande statut);
    List<Demande> findByTypeDemandeOrderByDateSoumissionDesc(TypeDemande type);
    List<Demande> findByStatutDemandeurOrderByDateSoumissionDesc(StatutDemande statut);
    List<Demande> findByStatutDemandeurInOrderByDateSoumissionDesc(List<StatutDemande> statuts);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.id = :demandeurId AND d.statutValidateur = :statut")
    List<Demande> findByDemandeurAndStatutValidateur(@Param("demandeurId") Long demandeurId, @Param("statut") StatutDemande statut);

    @Query("SELECT d FROM Demande d WHERE d.statutValidateur = :statut AND d.typeDemande = :type")
    List<Demande> findByStatutValidateurAndType(@Param("statut") StatutDemande statut, @Param("type") TypeDemande type);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.id = :demandeurId AND d.typeDemande = :type AND d.statutDemandeur = :statut")
    List<Demande> findByDemandeurAndTypeAndStatutDemandeur(@Param("demandeurId") Long demandeurId, @Param("type") TypeDemande type, @Param("statut") StatutDemande statut);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.id = :demandeurId AND d.typeDemande = :type AND d.statutValidateur = :statut")
    List<Demande> findByDemandeurAndTypeAndStatutValidateur(@Param("demandeurId") Long demandeurId, @Param("type") TypeDemande type, @Param("statut") StatutDemande statut);

    @Query("SELECT COUNT(d) FROM Demande d WHERE d.typeDemande = :type AND d.statutDemandeur = :statut")
    long countByTypeAndStatutDemandeur(@Param("type") TypeDemande type, @Param("statut") StatutDemande statut);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.service.direction.id = :directionId AND d.statutValidateur = :statut")
    List<Demande> findByDirectionAndStatutValidateur(@Param("directionId") Long directionId, @Param("statut") StatutDemande statut);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.service.direction.id = :directionId AND d.statutValidateur = :statut AND d.typeDemande = :type")
    List<Demande> findByDirectionAndStatutValidateurAndType(@Param("directionId") Long directionId, @Param("statut") StatutDemande statut, @Param("type") TypeDemande type);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.service.id = :serviceId AND d.statutValidateur = :statut")
    List<Demande> findByServiceAndStatutValidateur(@Param("serviceId") Long serviceId, @Param("statut") StatutDemande statut);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.service.id = :serviceId AND d.statutValidateur = :statut AND d.typeDemande = :type")
    List<Demande> findByServiceAndStatutValidateurAndType(@Param("serviceId") Long serviceId, @Param("statut") StatutDemande statut, @Param("type") TypeDemande type);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.id = :demandeurId")
    List<Demande> findAllByDemandeur(@Param("demandeurId") Long demandeurId);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.id = :demandeurId AND d.typeDemande = :type")
    List<Demande> findAllByDemandeurAndType(@Param("demandeurId") Long demandeurId, @Param("type") TypeDemande type);

    @Query("SELECT COUNT(d) FROM Demande d WHERE d.demandeur.id = :demandeurId")
    long countByDemandeur(@Param("demandeurId") Long demandeurId);

    @Query("SELECT COUNT(d) FROM Demande d")
    long countAll();

    @Query("SELECT d FROM Demande d WHERE d.demandeur.service IS NULL AND d.demandeur.direction IS NULL AND d.statutValidateur = :statut AND d.typeDemande = :type")
    List<Demande> findEntitesDGByStatutValidateurAndType(@Param("statut") StatutDemande statut, @Param("type") TypeDemande type);

    @Query("SELECT d FROM Demande d WHERE d.demandeur.service IS NULL AND d.demandeur.direction IS NULL AND d.statutValidateur = :statut")
    List<Demande> findEntitesDGByStatutValidateur(@Param("statut") StatutDemande statut);
}
