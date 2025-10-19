package ma.formation.backend.services;

import ma.formation.backend.dto.FormationDTO;
import ma.formation.backend.entities.Formation;
import ma.formation.backend.entities.Formateur;
import ma.formation.backend.mappers.FormationMapper;
import ma.formation.backend.repositories.FormateurRepository;
import ma.formation.backend.repositories.FormationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormationService {

    private final FormationRepository formationRepository;
    private final FormateurRepository formateurRepository;
    private final FormationMapper formationMapper;

    public FormationService(FormationRepository formationRepository,
                            FormateurRepository formateurRepository,
                            FormationMapper formationMapper) {
        this.formationRepository = formationRepository;
        this.formateurRepository = formateurRepository;
        this.formationMapper = formationMapper;
    }

    // Récupérer toutes les formations
    public List<FormationDTO> getAllFormations() {
        return formationRepository.findAll()
                .stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer une formation par ID
    public FormationDTO getFormationById(Long id) {
        Formation formation = formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + id));
        return formationMapper.toDTO(formation);
    }

    // Créer une nouvelle formation
    public FormationDTO createFormation(FormationDTO formationDTO) {
        // Vérifier que le formateur existe
        Formateur formateur = formateurRepository.findById(formationDTO.getFormateurId())
                .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + formationDTO.getFormateurId()));

        Formation formation = formationMapper.toEntity(formationDTO, formateur);
        Formation savedFormation = formationRepository.save(formation);
        return formationMapper.toDTO(savedFormation);
    }

    // Mettre à jour une formation
    public FormationDTO updateFormation(Long id, FormationDTO formationDTO) {
        Formation existingFormation = formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + id));

        // Mettre à jour les champs de la formation
        formationMapper.updateEntityFromDTO(formationDTO, existingFormation);

        // Mettre à jour le formateur si nécessaire
        if (formationDTO.getFormateurId() != null &&
                !formationDTO.getFormateurId().equals(existingFormation.getFormateur().getId())) {

            Formateur newFormateur = formateurRepository.findById(formationDTO.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + formationDTO.getFormateurId()));

            existingFormation.setFormateur(newFormateur);
        }

        Formation updatedFormation = formationRepository.save(existingFormation);
        return formationMapper.toDTO(updatedFormation);
    }

    // Supprimer une formation
    public void deleteFormation(Long id) {
        Formation formation = formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + id));

        // Vérifier si la formation a des inscriptions associées
        if (!formation.getInscriptions().isEmpty()) {
            throw new RuntimeException("Cannot delete formation with associated inscriptions");
        }

        formationRepository.deleteById(id);
    }

    // Récupérer les formations par formateur
    public List<FormationDTO> getFormationsByFormateur(Long formateurId) {
        Formateur formateur = formateurRepository.findById(formateurId)
                .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + formateurId));

        return formationRepository.findByFormateur(formateur)
                .stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les formations par niveau
    public List<FormationDTO> getFormationsByNiveau(String niveau) {
        return formationRepository.findByNiveau(niveau)
                .stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les formations par titre (recherche)
    public List<FormationDTO> getFormationsByTitre(String titre) {
        return formationRepository.findByTitreContainingIgnoreCase(titre)
                .stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les formations par durée maximale
    public List<FormationDTO> getFormationsByDureeMax(int dureeMax) {
        return formationRepository.findByDureeLessThanEqual(dureeMax)
                .stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les formations par durée minimale
    public List<FormationDTO> getFormationsByDureeMin(int dureeMin) {
        return formationRepository.findByDureeGreaterThanEqual(dureeMin)
                .stream()
                .map(formationMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Compter le nombre total de formations
    public long countFormations() {
        return formationRepository.count();
    }

    // Récupérer l'entity Formation complète (pour usage interne)
    public Formation getFullFormationById(Long id) {
        return formationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + id));
    }

    // Récupérer les formations avec le nombre d'inscriptions
    public List<FormationDTO> getFormationsWithInscriptionCount() {
        return formationRepository.findAll()
                .stream()
                .map(formation -> {
                    FormationDTO dto = formationMapper.toDTO(formation);
                    // Vous pouvez ajouter le count d'inscriptions si besoin
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
