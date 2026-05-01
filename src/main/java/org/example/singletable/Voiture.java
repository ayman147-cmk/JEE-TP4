package org.example.singletable;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("VOITURE")
public class Voiture extends Vehicule {

    @NotNull(message = "Nombre de portes requis")
    @Min(2)
    @Max(5)
    private Integer nombrePortes;

    private Boolean climatisation;

    private String typeCarburant;

    public Voiture() {
        super();
    }

    public Voiture(String marque, String modele, LocalDate anneeFabrication, Double prix,
                   Integer nombrePortes, Boolean climatisation, String typeCarburant) {
        super(marque, modele, anneeFabrication, prix);
        this.nombrePortes = nombrePortes;
        this.climatisation = climatisation;
        this.typeCarburant = typeCarburant;
    }

    public Integer getNombrePortes() { return nombrePortes; }
    public Boolean getClimatisation() { return climatisation; }
    public String getTypeCarburant() { return typeCarburant; }

    public Voiture setNombrePortes(Integer nombrePortes) {
        this.nombrePortes = nombrePortes;
        return this;
    }

    public Voiture setClimatisation(Boolean climatisation) {
        this.climatisation = climatisation;
        return this;
    }

    public Voiture setTypeCarburant(String typeCarburant) {
        this.typeCarburant = typeCarburant;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [Portes=%d, Clim=%b, Carburant=%s]",
                super.toString(), nombrePortes, climatisation, typeCarburant);
    }
}