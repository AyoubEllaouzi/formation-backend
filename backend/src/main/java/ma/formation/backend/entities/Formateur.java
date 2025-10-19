package ma.formation.backend.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Formateur {
    @Id @GeneratedValue
    private Long id;
    private String specialite;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "formateur")
    private List<Formation> formations;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Formation> getFormations() {
        return formations;
    }

    public void setFormations(List<Formation> formations) {
        this.formations = formations;
    }

    @Override
    public String toString() {
        return "Formateur{" +
                "id=" + id +
                ", specialite='" + specialite + '\'' +
                ", user=" + user +
                ", formations=" + formations +
                '}';
    }
}
