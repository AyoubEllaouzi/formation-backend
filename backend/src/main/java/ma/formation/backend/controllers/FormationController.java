package ma.formation.backend.controllers;

import ma.formation.backend.dto.FormationDTO;
import ma.formation.backend.services.FormationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
public class FormationController {

    private final FormationService formationService;

    public FormationController(FormationService formationService) {
        this.formationService = formationService;
    }

    @GetMapping
    public ResponseEntity<List<FormationDTO>> getAllFormations() {
        return ResponseEntity.ok(formationService.getAllFormations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormationDTO> getFormationById(@PathVariable Long id) {
        return ResponseEntity.ok(formationService.getFormationById(id));
    }

    @GetMapping("/formateur/{formateurId}")
    public ResponseEntity<List<FormationDTO>> getFormationsByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(formationService.getFormationsByFormateur(formateurId));
    }

    @GetMapping("/niveau/{niveau}")
    public ResponseEntity<List<FormationDTO>> getFormationsByNiveau(@PathVariable String niveau) {
        return ResponseEntity.ok(formationService.getFormationsByNiveau(niveau));
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<FormationDTO>> searchFormationsByTitre(@RequestParam String titre) {
        return ResponseEntity.ok(formationService.getFormationsByTitre(titre));
    }

    @GetMapping("/duree/max/{dureeMax}")
    public ResponseEntity<List<FormationDTO>> getFormationsByDureeMax(@PathVariable int dureeMax) {
        return ResponseEntity.ok(formationService.getFormationsByDureeMax(dureeMax));
    }

    @GetMapping("/duree/min/{dureeMin}")
    public ResponseEntity<List<FormationDTO>> getFormationsByDureeMin(@PathVariable int dureeMin) {
        return ResponseEntity.ok(formationService.getFormationsByDureeMin(dureeMin));
    }

    @PostMapping
    public ResponseEntity<FormationDTO> createFormation(@RequestBody FormationDTO formationDTO) {
        return ResponseEntity.ok(formationService.createFormation(formationDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormationDTO> updateFormation(@PathVariable Long id, @RequestBody FormationDTO formationDTO) {
        return ResponseEntity.ok(formationService.updateFormation(id, formationDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormation(@PathVariable Long id) {
        formationService.deleteFormation(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countFormations() {
        return ResponseEntity.ok(formationService.countFormations());
    }

    @GetMapping("/populaires")
    public ResponseEntity<List<FormationDTO>> getPopularFormations() {
        return ResponseEntity.ok(formationService.getFormationsWithInscriptionCount());
    }
}
