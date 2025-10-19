package ma.formation.backend.controllers;

import ma.formation.backend.dto.InscriptionDTO;
import ma.formation.backend.services.InscriptionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {

    private final InscriptionService inscriptionService;

    public InscriptionController(InscriptionService inscriptionService) {
        this.inscriptionService = inscriptionService;
    }

    @GetMapping
    public ResponseEntity<List<InscriptionDTO>> getAllInscriptions() {
        return ResponseEntity.ok(inscriptionService.getAllInscriptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InscriptionDTO> getInscriptionById(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.getInscriptionById(id));
    }

    @GetMapping("/formation/{formationId}")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsByFormation(@PathVariable Long formationId) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsByFormation(formationId));
    }

    @GetMapping("/apprenant/{apprenantId}")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsByApprenant(@PathVariable Long apprenantId) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsByApprenant(apprenantId));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsByStatut(statut));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsByDate(date));
    }

    @GetMapping("/dates")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsBetweenDates(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsBetweenDates(startDate, endDate));
    }

    @PostMapping
    public ResponseEntity<InscriptionDTO> createInscription(@RequestBody InscriptionDTO inscriptionDTO) {
        return ResponseEntity.ok(inscriptionService.createInscription(inscriptionDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InscriptionDTO> updateInscription(@PathVariable Long id, @RequestBody InscriptionDTO inscriptionDTO) {
        return ResponseEntity.ok(inscriptionService.updateInscription(id, inscriptionDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInscription(@PathVariable Long id) {
        inscriptionService.deleteInscription(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> checkApprenantRegistration(
            @RequestParam Long apprenantId,
            @RequestParam Long formationId) {
        return ResponseEntity.ok(inscriptionService.isApprenantRegisteredToFormation(apprenantId, formationId));
    }

    @GetMapping("/formation/{formationId}/count")
    public ResponseEntity<Long> countInscriptionsByFormation(@PathVariable Long formationId) {
        return ResponseEntity.ok(inscriptionService.countInscriptionsByFormation(formationId));
    }

    @GetMapping("/apprenant/{apprenantId}/count")
    public ResponseEntity<Long> countInscriptionsByApprenant(@PathVariable Long apprenantId) {
        return ResponseEntity.ok(inscriptionService.countInscriptionsByApprenant(apprenantId));
    }
}