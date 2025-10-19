package ma.formation.backend.controllers;

import ma.formation.backend.dto.ApprenantDTO;
import ma.formation.backend.services.ApprenantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apprenants")
public class ApprenantController {

    private final ApprenantService apprenantService;

    public ApprenantController(ApprenantService apprenantService) {
        this.apprenantService = apprenantService;
    }

    @GetMapping
    public ResponseEntity<List<ApprenantDTO>> getAllApprenants() {
        return ResponseEntity.ok(apprenantService.getAllApprenants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApprenantDTO> getApprenantById(@PathVariable Long id) {
        return ResponseEntity.ok(apprenantService.getApprenantById(id));
    }

    @PostMapping
    public ResponseEntity<ApprenantDTO> createApprenant(@RequestBody ApprenantDTO apprenantDTO) {
        return ResponseEntity.ok(apprenantService.createApprenant(apprenantDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApprenantDTO> updateApprenant(@PathVariable Long id, @RequestBody ApprenantDTO apprenantDTO) {
        return ResponseEntity.ok(apprenantService.updateApprenant(id, apprenantDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApprenant(@PathVariable Long id) {
        apprenantService.deleteApprenant(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApprenantDTO> getApprenantByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(apprenantService.getApprenantByUserId(userId));
    }
}