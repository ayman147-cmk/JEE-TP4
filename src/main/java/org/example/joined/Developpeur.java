package org.example.joined;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "developpeurs")
public class Developpeur extends Employe {

    private String langage;
    private String specialite;
    private Integer anneeExperience;

    public Developpeur() {
        super();
    }

    public Developpeur(String nom, String prenom, String email, LocalDate dateEmbauche,
                       String langage, String specialite, Integer anneeExperience) {
        super(nom, prenom, email, dateEmbauche);
        this.langage = langage;
        this.specialite = specialite;
        this.anneeExperience = anneeExperience;
    }

    public String getLangage() { return langage; }
    public String getSpecialite() { return specialite; }
    public Integer getAnneeExperience() { return anneeExperience; }

    public Developpeur setLangage(String langage) {
        this.langage = langage;
        return this;
    }

    public Developpeur setSpecialite(String specialite) {
        this.specialite = specialite;
        return this;
    }

    public Developpeur setAnneeExperience(Integer anneeExperience) {
        this.anneeExperience = anneeExperience;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [Langage=%s, Spécialité=%s, Exp=%d ans]",
                super.toString(), langage, specialite, anneeExperience);
    }
}