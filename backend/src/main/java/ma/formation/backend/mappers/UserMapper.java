package ma.formation.backend.mappers;

import ma.formation.backend.dto.UserDTO;
import ma.formation.backend.entities.User;
import ma.formation.backend.enums.Role;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Convertir Entity vers DTO
    public UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(generateUsername(user.getFirstName(), user.getLastName()));
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        return dto;
    }

    // Convertir DTO vers Entity (pour la création)
    public User toEntity(UserDTO userDTO) {
        if (userDTO == null) {
            return null;
        }

        User user = new User();
        user.setId(userDTO.getId());

        // Extraire firstname et lastname du username si possible
        if (userDTO.getUsername() != null) {
            String[] nameParts = extractNamesFromUsername(userDTO.getUsername());
            user.setFirstName(nameParts[0]);
            user.setLastName(nameParts[1]);
        }

        user.setEmail(userDTO.getEmail());
        user.setRole(userDTO.getRole());
        // Note: password, age, phoneNumber ne sont pas dans le DTO
        // Ils doivent être gérés séparément

        return user;
    }

    // Mettre à jour une entity existante avec les données du DTO
    public void updateEntityFromDTO(UserDTO userDTO, User user) {
        if (userDTO == null || user == null) {
            return;
        }

        // Mettre à jour le username (ce qui affecte firstname et lastname)
        if (userDTO.getUsername() != null && !userDTO.getUsername().isEmpty()) {
            String[] nameParts = extractNamesFromUsername(userDTO.getUsername());
            user.setFirstName(nameParts[0]);
            user.setLastName(nameParts[1]);
        }

        user.setEmail(userDTO.getEmail());
        user.setRole(userDTO.getRole());
    }

    // Méthode utilitaire pour générer un username à partir du prénom et nom
    private String generateUsername(String firstName, String lastName) {
        if (firstName == null || lastName == null) {
            return null;
        }

        String cleanFirstName = firstName.trim().toLowerCase();
        String cleanLastName = lastName.trim().toLowerCase();

        if (cleanFirstName.isEmpty() || cleanLastName.isEmpty()) {
            return null;
        }

        return cleanFirstName + "." + cleanLastName;
    }

    // Méthode utilitaire pour extraire firstname et lastname du username
    private String[] extractNamesFromUsername(String username) {
        if (username == null || username.isEmpty()) {
            return new String[]{"", ""};
        }

        String[] parts = username.split("\\.");
        if (parts.length >= 2) {
            String firstName = capitalize(parts[0]);
            String lastName = capitalize(parts[1]);
            return new String[]{firstName, lastName};
        } else {
            // Si le format n'est pas prénom.nom, mettre tout dans le firstname
            return new String[]{capitalize(username), ""};
        }
    }

    // Capitaliser la première lettre
    private String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    // Méthode pour créer un User complet (avec tous les champs)
    public User toFullEntity(String firstName, String lastName, int age,
                             String phoneNumber, String email, String password, Role role) {
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setAge(age);
        user.setPhoneNumber(phoneNumber);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);

        return user;
    }

    // Méthode pour convertir vers un DTO détaillé (si besoin plus tard)
    public UserDTO toDetailedDTO(User user) {
        if (user == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(generateUsername(user.getFirstName(), user.getLastName()));
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        return dto;
    }
}
