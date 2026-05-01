package org.example.joined;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "managers")
public class Manager extends Employe {

    private String service;
    private Integer nombreSubordonnes;
    private Double bonus;

    public Manager() {
        super();
    }

    public Manager(String nom, String prenom, String email, LocalDate dateEmbauche,
                   String service, Integer nombreSubordonnes, Double bonus) {
        super(nom, prenom, email, dateEmbauche);
        this.service = service;
        this.nombreSubordonnes = nombreSubordonnes;
        this.bonus = bonus;
    }

    public String getService() { return service; }
    public Integer getNombreSubordonnes() { return nombreSubordonnes; }
    public Double getBonus() { return bonus; }

    public Manager setService(String service) {
        this.service = service;
        return this;
    }

    public Manager setNombreSubordonnes(Integer nombreSubordonnes) {
        this.nombreSubordonnes = nombreSubordonnes;
        return this;
    }

    public Manager setBonus(Double bonus) {
        this.bonus = bonus;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [Service=%s, Subordonnés=%d, Bonus=%.2f]",
                super.toString(), service, nombreSubordonnes, bonus);
    }
}