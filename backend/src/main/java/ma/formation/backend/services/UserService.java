package ma.formation.backend.services;

import ma.formation.backend.repositories.UserRepository;
import ma.formation.backend.dto.UserDTO;
import ma.formation.backend.entities.User;
import ma.formation.backend.enums.Role;
import ma.formation.backend.mappers.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    // Récupérer tous les utilisateurs
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Récupérer un utilisateur par ID
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return userMapper.toDTO(user);
    }

    // Créer un nouvel utilisateur (version basique avec DTO)
    public UserDTO createUser(UserDTO userDTO) {
        // Vérifier si l'email existe déjà
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("Email already exists: " + userDTO.getEmail());
        }

        User user = userMapper.toEntity(userDTO);
        User savedUser = userRepository.save(user);
        return userMapper.toDTO(savedUser);
    }

    // Créer un utilisateur complet (avec tous les champs)
    public UserDTO createFullUser(String firstName, String lastName, int age,
                                  String phoneNumber, String email, String password, Role role) {
        // Vérifier si l'email existe déjà
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists: " + email);
        }

        User user = userMapper.toFullEntity(firstName, lastName, age, phoneNumber, email, password, role);
        User savedUser = userRepository.save(user);
        return userMapper.toDTO(savedUser);
    }

    // Mettre à jour un utilisateur
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        // Vérifier si l'email est changé et s'il existe déjà
        if (userDTO.getEmail() != null &&
                !userDTO.getEmail().equals(existingUser.getEmail()) &&
                userRepository.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("Email already exists: " + userDTO.getEmail());
        }

        userMapper.updateEntityFromDTO(userDTO, existingUser);
        User updatedUser = userRepository.save(existingUser);
        return userMapper.toDTO(updatedUser);
    }

    // Mettre à jour le mot de passe
    public void updatePassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        user.setPassword(newPassword);
        userRepository.save(user);
    }

    // Supprimer un utilisateur
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    // Récupérer un utilisateur par email
    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        return userMapper.toDTO(user);
    }

    // Récupérer les utilisateurs par rôle
    public List<UserDTO> getUsersByRole(Role role) {
        return userRepository.findByRole(role)
                .stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Vérifier si un email existe
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // Récupérer l'entity User complète (pour usage interne)
    public User getFullUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Mettre à jour les informations personnelles
    public UserDTO updatePersonalInfo(Long id, String firstName, String lastName,
                                      int age, String phoneNumber) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setAge(age);
        user.setPhoneNumber(phoneNumber);

        User updatedUser = userRepository.save(user);
        return userMapper.toDTO(updatedUser);
    }
}