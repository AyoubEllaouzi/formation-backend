package ma.formation.backend.mappers;

import ma.formation.backend.dto.FormationDTO;
import ma.formation.backend.entities.Formation;
import ma.formation.backend.entities.Formateur;
import org.springframework.stereotype.Component;

@Component
public class FormationMapper {

    // Convertir Entity vers DTO
    public FormationDTO toDTO(Formation formation) {
        if (formation == null) {
            return null;
        }

        FormationDTO dto = new FormationDTO();
        dto.setId(formation.getId());
        dto.setTitre(formation.getTitre());
        dto.setDescription(formation.getDescription());
        dto.setNiveau(formation.getNiveau());
        dto.setDuree(formation.getDuree());

        // Récupérer l'ID du formateur associé
        if (formation.getFormateur() != null) {
            dto.setFormateurId(formation.getFormateur().getId());
        }

        return dto;
    }

    // Convertir DTO vers Entity (pour la création)
    public Formation toEntity(FormationDTO formationDTO, Formateur formateur) {
        if (formationDTO == null) {
            return null;
        }

        Formation formation = new Formation();
        formation.setId(formationDTO.getId());
        formation.setTitre(formationDTO.getTitre());
        formation.setDescription(formationDTO.getDescription());
        formation.setNiveau(formationDTO.getNiveau());
        formation.setDuree(formationDTO.getDuree());
        formation.setFormateur(formateur);

        return formation;
    }

    // Convertir DTO vers Entity (pour la mise à jour - sans formateur)
    public Formation toEntity(FormationDTO formationDTO) {
        if (formationDTO == null) {
            return null;
        }

        Formation formation = new Formation();
        formation.setId(formationDTO.getId());
        formation.setTitre(formationDTO.getTitre());
        formation.setDescription(formationDTO.getDescription());
        formation.setNiveau(formationDTO.getNiveau());
        formation.setDuree(formationDTO.getDuree());
        // Note: Formateur n'est pas mis à jour ici, doit être géré séparément

        return formation;
    }

    // Mettre à jour une entity existante avec les données du DTO
    public void updateEntityFromDTO(FormationDTO formationDTO, Formation formation) {
        if (formationDTO == null || formation == null) {
            return;
        }

        formation.setTitre(formationDTO.getTitre());
        formation.setDescription(formationDTO.getDescription());
        formation.setNiveau(formationDTO.getNiveau());
        formation.setDuree(formationDTO.getDuree());
        // Formateur n'est pas mis à jour ici pour éviter les modifications accidentelles
    }
}
