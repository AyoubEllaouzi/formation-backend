package ma.formation.backend.dto;

import java.time.LocalDate;

public class InscriptionDTO {
    private Long id;
    private LocalDate dateInscription;
    private String statut;
    private String formationId;
    private String apprenantId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getFormationId() {
        return formationId;
    }

    public void setFormationId(String formationId) {
        this.formationId = formationId;
    }

    public String getApprenantId() {
        return apprenantId;
    }

    public void setApprenantId(String apprenantId) {
        this.apprenantId = apprenantId;
    }
}
