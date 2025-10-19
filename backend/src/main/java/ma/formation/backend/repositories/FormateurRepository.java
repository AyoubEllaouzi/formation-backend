package ma.formation.backend.repositories;

import ma.formation.backend.entities.Formateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormateurRepository extends JpaRepository<Formateur, Long> {

    // Vérifier si un utilisateur est déjà associé à un formateur
    boolean existsByUserId(Long userId);

    // Vérifier si un utilisateur est associé à un autre formateur (pour l'update)
    boolean existsByUserIdAndIdNot(Long userId, Long formateurId);

    // Trouver un formateur par son user ID
    Optional<Formateur> findByUserId(Long userId);

    // Trouver les formateurs par spécialité (case insensitive)
    @Query("SELECT f FROM Formateur f WHERE LOWER(f.specialite) LIKE LOWER(CONCAT('%', :specialite, '%'))")
    List<Formateur> findBySpecialiteContainingIgnoreCase(@Param("specialite") String specialite);

    // Trouver les formateurs avec le nombre de formations
    @Query("SELECT f, COUNT(fm) as formationCount FROM Formateur f LEFT JOIN f.formations fm GROUP BY f")
    List<Object[]> findFormateursWithFormationCount();

    // Trouver les formateurs sans formations
    @Query("SELECT f FROM Formateur f WHERE f.formations IS EMPTY")
    List<Formateur> findFormateursWithoutFormations();

}