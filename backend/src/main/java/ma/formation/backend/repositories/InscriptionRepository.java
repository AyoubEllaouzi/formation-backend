package ma.formation.backend.repositories;

import ma.formation.backend.entities.Apprenant;
import ma.formation.backend.entities.Formation;
import ma.formation.backend.entities.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    // Trouver les inscriptions par formation
    List<Inscription> findByFormation(Formation formation);

    // Trouver les inscriptions par apprenant
    List<Inscription> findByApprenant(Apprenant apprenant);

    // Trouver les inscriptions par statut
    List<Inscription> findByStatut(String statut);

    // Trouver les inscriptions par date
    List<Inscription> findByDateInscription(LocalDate dateInscription);

    // Trouver les inscriptions entre deux dates
    List<Inscription> findByDateInscriptionBetween(LocalDate startDate, LocalDate endDate);

    // Vérifier si un apprenant est déjà inscrit à une formation
    boolean existsByFormationAndApprenant(Formation formation, Apprenant apprenant);

    // Compter les inscriptions par formation
    long countByFormation(Formation formation);

    // Compter les inscriptions par apprenant
    long countByApprenant(Apprenant apprenant);

    // Trouver les inscriptions avec les détails de formation et apprenant
    @Query("SELECT i FROM Inscription i JOIN FETCH i.formation JOIN FETCH i.apprenant WHERE i.id = :id")
    Inscription findByIdWithDetails(@Param("id") Long id);

    // Trouver les inscriptions récentes (derniers 30 jours)
    @Query("SELECT i FROM Inscription i WHERE i.dateInscription >= :startDate")
    List<Inscription> findRecentInscriptions(@Param("startDate") LocalDate startDate);

    // Statistiques d'inscriptions par mois
    @Query("SELECT MONTH(i.dateInscription), YEAR(i.dateInscription), COUNT(i) FROM Inscription i GROUP BY MONTH(i.dateInscription), YEAR(i.dateInscription) ORDER BY YEAR(i.dateInscription), MONTH(i.dateInscription)")
    List<Object[]> getInscriptionStatisticsByMonth();

}
