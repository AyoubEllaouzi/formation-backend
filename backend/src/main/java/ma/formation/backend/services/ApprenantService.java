package ma.formation.backend.services;

import ma.formation.backend.repositories.ApprenantRepository;
import ma.formation.backend.repositories.UserRepository;
import ma.formation.backend.dto.ApprenantDTO;
import ma.formation.backend.entities.Apprenant;
import ma.formation.backend.entities.User;
import ma.formation.backend.mappers.ApprenantMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApprenantService {

    private final ApprenantRepository apprenantRepository;
    private final UserRepository userRepository;
    private final ApprenantMapper apprenantMapper;

    public ApprenantService(ApprenantRepository apprenantRepository,
                            UserRepository userRepository,
                            ApprenantMapper apprenantMapper) {
        this.apprenantRepository = apprenantRepository;
        this.userRepository = userRepository;
        this.apprenantMapper = apprenantMapper;
    }

    public List<ApprenantDTO> getAllApprenants() {
        return apprenantRepository.findAll()
                .stream()
                .map(apprenantMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ApprenantDTO getApprenantById(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + id));
        return apprenantMapper.toDTO(apprenant);
    }

    public ApprenantDTO createApprenant(ApprenantDTO apprenantDTO) {
        // Vérifier que l'utilisateur existe
        User user = userRepository.findById(apprenantDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + apprenantDTO.getUserId()));

        // Vérifier que l'utilisateur n'est pas déjà utilisé par un autre apprenant
        if (apprenantRepository.existsByUserId(apprenantDTO.getUserId())) {
            throw new RuntimeException("User is already associated with another apprenant");
        }

        Apprenant apprenant = apprenantMapper.toEntity(apprenantDTO, user);
        Apprenant savedApprenant = apprenantRepository.save(apprenant);
        return apprenantMapper.toDTO(savedApprenant);
    }

    public ApprenantDTO updateApprenant(Long id, ApprenantDTO apprenantDTO) {
        Apprenant existingApprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Apprenant not found with id: " + id));

        // Mettre à jour les champs de l'apprenant
        apprenantMapper.updateEntityFromDTO(apprenantDTO, existingApprenant);

        // Mettre à jour l'utilisateur si nécessaire
        if (apprenantDTO.getUserId() != null &&
                !apprenantDTO.getUserId().equals(existingApprenant.getUser().getId())) {

            User newUser = userRepository.findById(apprenantDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + apprenantDTO.getUserId()));

            // Vérifier que le nouvel utilisateur n'est pas déjà utilisé
            if (apprenantRepository.existsByUserIdAndIdNot(apprenantDTO.getUserId(), id)) {
                throw new RuntimeException("User is already associated with another apprenant");
            }

            existingApprenant.setUser(newUser);
        }

        Apprenant updatedApprenant = apprenantRepository.save(existingApprenant);
        return apprenantMapper.toDTO(updatedApprenant);
    }

    public void deleteApprenant(Long id) {
        if (!apprenantRepository.existsById(id)) {
            throw new RuntimeException("Apprenant not found with id: " + id);
        }
        apprenantRepository.deleteById(id);
    }

    public ApprenantDTO getApprenantByUserId(Long userId) {
        Apprenant apprenant = apprenantRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Apprenant not found for user id: " + userId));
        return apprenantMapper.toDTO(apprenant);
    }
}
