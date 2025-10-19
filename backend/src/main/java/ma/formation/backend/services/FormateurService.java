package ma.formation.backend.services;

import ma.formation.backend.dto.FormateurDTO;
import ma.formation.backend.entities.Formateur;
import ma.formation.backend.entities.User;
import ma.formation.backend.mappers.FormateurMapper;
import ma.formation.backend.repositories.FormateurRepository;
import ma.formation.backend.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FormateurService {

    private final FormateurRepository formateurRepository;
    private final UserRepository userRepository;
    private final FormateurMapper formateurMapper;

    public FormateurService(FormateurRepository formateurRepository,
                            UserRepository userRepository,
                            FormateurMapper formateurMapper) {
        this.formateurRepository = formateurRepository;
        this.userRepository = userRepository;
        this.formateurMapper = formateurMapper;
    }

    // Récupérer tous les formateurs
    public List<FormateurDTO> getAllFormateurs() {
        return formateurRepository.findAll()
                .stream()
                .map(formateurMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer un formateur par ID
    public FormateurDTO getFormateurById(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + id));
        return formateurMapper.toDTO(formateur);
    }

    // Créer un nouveau formateur
    public FormateurDTO createFormateur(FormateurDTO formateurDTO) {
        // Vérifier que l'utilisateur existe
        User user = userRepository.findById(formateurDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + formateurDTO.getUserId()));

        // Vérifier que l'utilisateur n'est pas déjà utilisé par un autre formateur
        if (formateurRepository.existsByUserId(formateurDTO.getUserId())) {
            throw new RuntimeException("User is already associated with another formateur");
        }

        Formateur formateur = formateurMapper.toEntity(formateurDTO, user);
        Formateur savedFormateur = formateurRepository.save(formateur);
        return formateurMapper.toDTO(savedFormateur);
    }

    // Mettre à jour un formateur
    public FormateurDTO updateFormateur(Long id, FormateurDTO formateurDTO) {
        Formateur existingFormateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + id));

        // Mettre à jour les champs du formateur
        formateurMapper.updateEntityFromDTO(formateurDTO, existingFormateur);

        // Mettre à jour l'utilisateur si nécessaire
        if (formateurDTO.getUserId() != null &&
                !formateurDTO.getUserId().equals(existingFormateur.getUser().getId())) {

            User newUser = userRepository.findById(formateurDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + formateurDTO.getUserId()));

            // Vérifier que le nouvel utilisateur n'est pas déjà utilisé
            if (formateurRepository.existsByUserIdAndIdNot(formateurDTO.getUserId(), id)) {
                throw new RuntimeException("User is already associated with another formateur");
            }

            existingFormateur.setUser(newUser);
        }

        Formateur updatedFormateur = formateurRepository.save(existingFormateur);
        return formateurMapper.toDTO(updatedFormateur);
    }

    // Supprimer un formateur
    public void deleteFormateur(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + id));

        // Vérifier si le formateur a des formations associées
        if (!formateur.getFormations().isEmpty()) {
            throw new RuntimeException("Cannot delete formateur with associated formations");
        }

        formateurRepository.deleteById(id);
    }

    // Récupérer un formateur par user ID
    public FormateurDTO getFormateurByUserId(Long userId) {
        Formateur formateur = formateurRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Formateur not found for user id: " + userId));
        return formateurMapper.toDTO(formateur);
    }

    // Récupérer les formateurs par spécialité
    public List<FormateurDTO> getFormateursBySpecialite(String specialite) {
        return formateurRepository.findBySpecialiteContainingIgnoreCase(specialite)
                .stream()
                .map(formateurMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Vérifier si un formateur existe par user ID
    public boolean existsByUserId(Long userId) {
        return formateurRepository.existsByUserId(userId);
    }

    // Récupérer l'entity Formateur complète (pour usage interne)
    public Formateur getFullFormateurById(Long id) {
        return formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found with id: " + id));
    }

    // Compter le nombre total de formateurs
    public long countFormateurs() {
        return formateurRepository.count();
    }
}
