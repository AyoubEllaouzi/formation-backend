package ma.formation.backend.repositories;

import ma.formation.backend.entities.Formateur;
import ma.formation.backend.entities.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormationRepository extends JpaRepository<Formation, Long> {

    // Trouver les formations par formateur
    List<Formation> findByFormateur(Formateur formateur);

    // Trouver les formations par niveau
    List<Formation> findByNiveau(String niveau);

    // Trouver les formations par titre (case insensitive)
    @Query("SELECT f FROM Formation f WHERE LOWER(f.titre) LIKE LOWER(CONCAT('%', :titre, '%'))")
    List<Formation> findByTitreContainingIgnoreCase(@Param("titre") String titre);

    // Trouver les formations par durée maximale
    List<Formation> findByDureeLessThanEqual(int dureeMax);

    // Trouver les formations par durée minimale
    List<Formation> findByDureeGreaterThanEqual(int dureeMin);

    // Trouver les formations par plage de durée
    @Query("SELECT f FROM Formation f WHERE f.duree BETWEEN :dureeMin AND :dureeMax")
    List<Formation> findByDureeBetween(@Param("dureeMin") int dureeMin, @Param("dureeMax") int dureeMax);

    // Trouver les formations avec le nombre d'inscriptions
    @Query("SELECT f, COUNT(i) as inscriptionCount FROM Formation f LEFT JOIN f.inscriptions i GROUP BY f")
    List<Object[]> findFormationsWithInscriptionCount();

    // Trouver les formations sans inscriptions
    @Query("SELECT f FROM Formation f WHERE f.inscriptions IS EMPTY")
    List<Formation> findFormationsWithoutInscriptions();

    // Trouver les formations populaires (avec le plus d'inscriptions)
    @Query("SELECT f FROM Formation f LEFT JOIN f.inscriptions i GROUP BY f ORDER BY COUNT(i) DESC")
    List<Formation> findPopularFormations();
}
