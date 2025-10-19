package ma.formation.backend.mappers;

import ma.formation.backend.dto.ApprenantDTO;
import ma.formation.backend.entities.Apprenant;
import ma.formation.backend.entities.User;
import org.springframework.stereotype.Component;

@Component
public class ApprenantMapper {
    // Convertir Entity vers DTO
    public ApprenantDTO toDTO(Apprenant apprenant) {
        if (apprenant == null) {
            return null;
        }

        ApprenantDTO dto = new ApprenantDTO();
        dto.setId(apprenant.getId());
        dto.setNiveauEtude(apprenant.getNiveauEtude());

        // Récupérer l'ID de l'utilisateur associé
        if (apprenant.getUser() != null) {
            dto.setUserId(apprenant.getUser().getId());
        }

        return dto;
    }

    // Convertir DTO vers Entity (pour la création)
    public Apprenant toEntity(ApprenantDTO apprenantDTO, User user) {
        if (apprenantDTO == null) {
            return null;
        }

        Apprenant apprenant = new Apprenant();
        apprenant.setId(apprenantDTO.getId());
        apprenant.setNiveauEtude(apprenantDTO.getNiveauEtude());
        apprenant.setUser(user);

        return apprenant;
    }

    // Convertir DTO vers Entity (pour la mise à jour)
    public Apprenant toEntity(ApprenantDTO apprenantDTO) {
        if (apprenantDTO == null) {
            return null;
        }

        Apprenant apprenant = new Apprenant();
        apprenant.setId(apprenantDTO.getId());
        apprenant.setNiveauEtude(apprenantDTO.getNiveauEtude());
        // Note: User n'est pas mis à jour ici, doit être géré séparément

        return apprenant;
    }

    // Mettre à jour une entity existante avec les données du DTO
    public void updateEntityFromDTO(ApprenantDTO apprenantDTO, Apprenant apprenant) {
        if (apprenantDTO == null || apprenant == null) {
            return;
        }

        apprenant.setNiveauEtude(apprenantDTO.getNiveauEtude());
        // User n'est pas mis à jour ici pour éviter les modifications accidentelles
    }
}
