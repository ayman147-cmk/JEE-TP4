package org.example.singletable;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("MOTO")
public class Moto extends Vehicule {

    @NotNull(message = "Cylindrée requise")
    @Min(50)
    @Max(2000)
    private Integer cylindree;

    private String typeTransmission;

    public Moto() {
        super();
    }

    public Moto(String marque, String modele, LocalDate anneeFabrication, Double prix,
                Integer cylindree, String typeTransmission) {
        super(marque, modele, anneeFabrication, prix);
        this.cylindree = cylindree;
        this.typeTransmission = typeTransmission;
    }

    public Integer getCylindree() { return cylindree; }
    public String getTypeTransmission() { return typeTransmission; }

    public Moto setCylindree(Integer cylindree) {
        this.cylindree = cylindree;
        return this;
    }

    public Moto setTypeTransmission(String typeTransmission) {
        this.typeTransmission = typeTransmission;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [Cylindrée=%dcc, Transmission=%s]",
                super.toString(), cylindree, typeTransmission);
    }
}