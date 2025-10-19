package ma.formation.backend.controllers;

import ma.formation.backend.dto.FormateurDTO;
import ma.formation.backend.services.FormateurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formateurs")
public class FormateurController {

    private final FormateurService formateurService;

    public FormateurController(FormateurService formateurService) {
        this.formateurService = formateurService;
    }

    @GetMapping
    public ResponseEntity<List<FormateurDTO>> getAllFormateurs() {
        return ResponseEntity.ok(formateurService.getAllFormateurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormateurDTO> getFormateurById(@PathVariable Long id) {
        return ResponseEntity.ok(formateurService.getFormateurById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<FormateurDTO> getFormateurByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(formateurService.getFormateurByUserId(userId));
    }

    @GetMapping("/specialite/{specialite}")
    public ResponseEntity<List<FormateurDTO>> getFormateursBySpecialite(@PathVariable String specialite) {
        return ResponseEntity.ok(formateurService.getFormateursBySpecialite(specialite));
    }

    @PostMapping
    public ResponseEntity<FormateurDTO> createFormateur(@RequestBody FormateurDTO formateurDTO) {
        return ResponseEntity.ok(formateurService.createFormateur(formateurDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormateurDTO> updateFormateur(@PathVariable Long id, @RequestBody FormateurDTO formateurDTO) {
        return ResponseEntity.ok(formateurService.updateFormateur(id, formateurDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormateur(@PathVariable Long id) {
        formateurService.deleteFormateur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/check-user/{userId}")
    public ResponseEntity<Boolean> checkUserIsFormateur(@PathVariable Long userId) {
        return ResponseEntity.ok(formateurService.existsByUserId(userId));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countFormateurs() {
        return ResponseEntity.ok(formateurService.countFormateurs());
    }
}
