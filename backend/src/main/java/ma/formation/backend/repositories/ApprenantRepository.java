package ma.formation.backend.repositories;

import ma.formation.backend.entities.Apprenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApprenantRepository extends JpaRepository<Apprenant, Long> {

    boolean existsByUserId(Long userId);

    // Vérifier si un utilisateur est associé à un autre apprenant (pour l'update)
    boolean existsByUserIdAndIdNot(Long userId, Long apprenantId);

    // Trouver un apprenant par son user ID
    Optional<Apprenant> findByUserId(Long userId);

    // Trouver les apprenants par niveau d'étude
    @Query("SELECT a FROM Apprenant a WHERE a.niveauEtude = :niveau")
    List<Apprenant> findByNiveauEtude(@Param("niveau") String niveau);
}
