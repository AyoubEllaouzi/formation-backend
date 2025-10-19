package ma.formation.backend.mappers;

import ma.formation.backend.dto.InscriptionDTO;
import ma.formation.backend.entities.Inscription;
import ma.formation.backend.entities.Formation;
import ma.formation.backend.entities.Apprenant;
import org.springframework.stereotype.Component;

@Component
public class InscriptionMapper {

    // Convertir Entity vers DTO
    public InscriptionDTO toDTO(Inscription inscription) {
        if (inscription == null) {
            return null;
        }

        InscriptionDTO dto = new InscriptionDTO();
        dto.setId(inscription.getId());
        dto.setDateInscription(inscription.getDateInscription());
        dto.setStatut(inscription.getStatut());

        // Récupérer les IDs des entités associées
        if (inscription.getFormation() != null) {
            dto.setFormationId(String.valueOf(inscription.getFormation().getId()));
        }

        if (inscription.getApprenant() != null) {
            dto.setApprenantId(String.valueOf(inscription.getApprenant().getId()));
        }

        return dto;
    }

    // Convertir DTO vers Entity (pour la création)
    public Inscription toEntity(InscriptionDTO inscriptionDTO, Formation formation, Apprenant apprenant) {
        if (inscriptionDTO == null) {
            return null;
        }

        Inscription inscription = new Inscription();
        inscription.setId(inscriptionDTO.getId());
        inscription.setDateInscription(inscriptionDTO.getDateInscription());
        inscription.setStatut(inscriptionDTO.getStatut());
        inscription.setFormation(formation);
        inscription.setApprenant(apprenant);

        return inscription;
    }

    // Convertir DTO vers Entity (pour la mise à jour - sans relations)
    public Inscription toEntity(InscriptionDTO inscriptionDTO) {
        if (inscriptionDTO == null) {
            return null;
        }

        Inscription inscription = new Inscription();
        inscription.setId(inscriptionDTO.getId());
        inscription.setDateInscription(inscriptionDTO.getDateInscription());
        inscription.setStatut(inscriptionDTO.getStatut());
        // Note: Formation et Apprenant ne sont pas mis à jour ici
        // Ils doivent être gérés séparément

        return inscription;
    }

    // Mettre à jour une entity existante avec les données du DTO
    public void updateEntityFromDTO(InscriptionDTO inscriptionDTO, Inscription inscription) {
        if (inscriptionDTO == null || inscription == null) {
            return;
        }

        inscription.setDateInscription(inscriptionDTO.getDateInscription());
        inscription.setStatut(inscriptionDTO.getStatut());
        // Formation et Apprenant ne sont pas mis à jour ici
        // pour éviter les modifications accidentelles
    }

    // Méthode utilitaire pour convertir String en Long
    private Long parseId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        try {
            return Long.parseLong(id);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid ID format: " + id);
        }
    }
}