package ma.formation.backend.mappers;

import ma.formation.backend.dto.FormateurDTO;
import ma.formation.backend.entities.Formateur;
import ma.formation.backend.entities.User;
import org.springframework.stereotype.Component;

@Component
public class FormateurMapper {

    // Convertir Entity vers DTO
    public FormateurDTO toDTO(Formateur formateur) {
        if (formateur == null) {
            return null;
        }

        FormateurDTO dto = new FormateurDTO();
        dto.setId(formateur.getId());
        dto.setSpecialite(formateur.getSpecialite());

        // Récupérer l'ID de l'utilisateur associé
        if (formateur.getUser() != null) {
            dto.setUserId(formateur.getUser().getId());
        }

        return dto;
    }

    // Convertir DTO vers Entity (pour la création)
    public Formateur toEntity(FormateurDTO formateurDTO, User user) {
        if (formateurDTO == null) {
            return null;
        }

        Formateur formateur = new Formateur();
        formateur.setId(formateurDTO.getId());
        formateur.setSpecialite(formateurDTO.getSpecialite());
        formateur.setUser(user);

        return formateur;
    }

    // Convertir DTO vers Entity (pour la mise à jour - sans user)
    public Formateur toEntity(FormateurDTO formateurDTO) {
        if (formateurDTO == null) {
            return null;
        }

        Formateur formateur = new Formateur();
        formateur.setId(formateurDTO.getId());
        formateur.setSpecialite(formateurDTO.getSpecialite());
        // Note: User n'est pas mis à jour ici, doit être géré séparément

        return formateur;
    }

    // Mettre à jour une entity existante avec les données du DTO
    public void updateEntityFromDTO(FormateurDTO formateurDTO, Formateur formateur) {
        if (formateurDTO == null || formateur == null) {
            return;
        }

        formateur.setSpecialite(formateurDTO.getSpecialite());
        // User n'est pas mis à jour ici pour éviter les modifications accidentelles
    }
}