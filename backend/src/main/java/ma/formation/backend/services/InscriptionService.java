package ma.formation.backend.services;

import ma.formation.backend.dto.InscriptionDTO;
import ma.formation.backend.entities.Inscription;
import ma.formation.backend.entities.Formation;
import ma.formation.backend.entities.Apprenant;
import ma.formation.backend.mappers.InscriptionMapper;
import ma.formation.backend.repositories.InscriptionRepository;
import ma.formation.backend.repositories.FormationRepository;
import ma.formation.backend.repositories.ApprenantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InscriptionService {

    private final InscriptionRepository inscriptionRepository;
    private final FormationRepository formationRepository;
    private final ApprenantRepository apprenantRepository;
    private final InscriptionMapper inscriptionMapper;

    public InscriptionService(InscriptionRepository inscriptionRepository,
                              FormationRepository formationRepository,
                              ApprenantRepository apprenantRepository,
                              InscriptionMapper inscriptionMapper) {
        this.inscriptionRepository = inscriptionRepository;
        this.formationRepository = formationRepository;
        this.apprenantRepository = apprenantRepository;
        this.inscriptionMapper = inscriptionMapper;
    }

    // Récupérer toutes les inscriptions
    public List<InscriptionDTO> getAllInscriptions() {
        return inscriptionRepository.findAll()
                .stream()
                .map(inscriptionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer une inscription par ID
    public InscriptionDTO getInscriptionById(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription not found with id: " + id));
        return inscriptionMapper.toDTO(inscription);
    }

    // Créer une nouvelle inscription
    public InscriptionDTO createInscription(InscriptionDTO inscriptionDTO) {
        // Vérifier que la formation existe
        Long formationId = parseId(inscriptionDTO.getFormationId());
        Formation formation = formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + formationId));

        // Vérifier que l'apprenant existe
        Long apprenantId = parseId(inscriptionDTO.getApprenantId());
        Apprenant apprenant = apprenantRepository.findById(apprenantId)
                .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + apprenantId));

        // Vérifier si l'apprenant est déjà inscrit à cette formation
        if (inscriptionRepository.existsByFormationAndApprenant(formation, apprenant)) {
            throw new RuntimeException("Apprenant is already registered for this formation");
        }

        // Définir la date d'inscription si non fournie
        if (inscriptionDTO.getDateInscription() == null) {
            inscriptionDTO.setDateInscription(LocalDate.now());
        }

        Inscription inscription = inscriptionMapper.toEntity(inscriptionDTO, formation, apprenant);
        Inscription savedInscription = inscriptionRepository.save(inscription);
        return inscriptionMapper.toDTO(savedInscription);
    }

    // Mettre à jour une inscription
    public InscriptionDTO updateInscription(Long id, InscriptionDTO inscriptionDTO) {
        Inscription existingInscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription not found with id: " + id));

        // Mettre à jour les champs de l'inscription
        inscriptionMapper.updateEntityFromDTO(inscriptionDTO, existingInscription);

        // Mettre à jour la formation si nécessaire
        if (inscriptionDTO.getFormationId() != null && !inscriptionDTO.getFormationId().isEmpty()) {
            Long formationId = parseId(inscriptionDTO.getFormationId());
            if (!formationId.equals(existingInscription.getFormation().getId())) {
                Formation newFormation = formationRepository.findById(formationId)
                        .orElseThrow(() -> new RuntimeException("Formation not found with id: " + formationId));
                existingInscription.setFormation(newFormation);
            }
        }

        // Mettre à jour l'apprenant si nécessaire
        if (inscriptionDTO.getApprenantId() != null && !inscriptionDTO.getApprenantId().isEmpty()) {
            Long apprenantId = parseId(inscriptionDTO.getApprenantId());
            if (!apprenantId.equals(existingInscription.getApprenant().getId())) {
                Apprenant newApprenant = apprenantRepository.findById(apprenantId)
                        .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + apprenantId));
                existingInscription.setApprenant(newApprenant);
            }
        }

        Inscription updatedInscription = inscriptionRepository.save(existingInscription);
        return inscriptionMapper.toDTO(updatedInscription);
    }

    // Supprimer une inscription
    public void deleteInscription(Long id) {
        if (!inscriptionRepository.existsById(id)) {
            throw new RuntimeException("Inscription not found with id: " + id);
        }
        inscriptionRepository.deleteById(id);
    }

    // Récupérer les inscriptions par formation
    public List<InscriptionDTO> getInscriptionsByFormation(Long formationId) {
        Formation formation = formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + formationId));

        return inscriptionRepository.findByFormation(formation)
                .stream()
                .map(inscriptionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les inscriptions par apprenant
    public List<InscriptionDTO> getInscriptionsByApprenant(Long apprenantId) {
        Apprenant apprenant = apprenantRepository.findById(apprenantId)
                .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + apprenantId));

        return inscriptionRepository.findByApprenant(apprenant)
                .stream()
                .map(inscriptionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les inscriptions par statut
    public List<InscriptionDTO> getInscriptionsByStatut(String statut) {
        return inscriptionRepository.findByStatut(statut)
                .stream()
                .map(inscriptionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les inscriptions par date
    public List<InscriptionDTO> getInscriptionsByDate(LocalDate date) {
        return inscriptionRepository.findByDateInscription(date)
                .stream()
                .map(inscriptionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer les inscriptions entre deux dates
    public List<InscriptionDTO> getInscriptionsBetweenDates(LocalDate startDate, LocalDate endDate) {
        return inscriptionRepository.findByDateInscriptionBetween(startDate, endDate)
                .stream()
                .map(inscriptionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Compter le nombre d'inscriptions par formation
    public long countInscriptionsByFormation(Long formationId) {
        Formation formation = formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + formationId));
        return inscriptionRepository.countByFormation(formation);
    }

    // Compter le nombre d'inscriptions par apprenant
    public long countInscriptionsByApprenant(Long apprenantId) {
        Apprenant apprenant = apprenantRepository.findById(apprenantId)
                .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + apprenantId));
        return inscriptionRepository.countByApprenant(apprenant);
    }

    // Vérifier si un apprenant est inscrit à une formation
    public boolean isApprenantRegisteredToFormation(Long apprenantId, Long formationId) {
        Apprenant apprenant = apprenantRepository.findById(apprenantId)
                .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + apprenantId));
        Formation formation = formationRepository.findById(formationId)
                .orElseThrow(() -> new RuntimeException("Formation not found with id: " + formationId));

        return inscriptionRepository.existsByFormationAndApprenant(formation, apprenant);
    }

    // Méthode utilitaire pour parser les IDs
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

    // Récupérer l'entity Inscription complète (pour usage interne)
    public Inscription getFullInscriptionById(Long id) {
        return inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription not found with id: " + id));
    }
}