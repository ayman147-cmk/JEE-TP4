package org.example.singletable;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PastOrPresent;
import javax.validation.constraints.Positive;
import java.time.LocalDate;

@Entity
@Table(name = "vehicules")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_vehicule", discriminatorType = DiscriminatorType.STRING)
public abstract class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @NotBlank(message = "Marque obligatoire")
    protected String marque;

    @NotBlank(message = "Modèle obligatoire")
    protected String modele;

    @NotNull
    @PastOrPresent
    protected LocalDate anneeFabrication;

    @NotNull
    @Positive
    protected Double prix;

    protected Vehicule() {
    }

    protected Vehicule(String marque, String modele, LocalDate anneeFabrication, Double prix) {
        this.marque = marque;
        this.modele = modele;
        this.anneeFabrication = anneeFabrication;
        this.prix = prix;
    }

    public Long getId() { return id; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public LocalDate getAnneeFabrication() { return anneeFabrication; }
    public Double getPrix() { return prix; }

    public Vehicule setMarque(String marque) {
        this.marque = marque;
        return this;
    }

    public Vehicule setModele(String modele) {
        this.modele = modele;
        return this;
    }

    public Vehicule setAnneeFabrication(LocalDate anneeFabrication) {
        this.anneeFabrication = anneeFabrication;
        return this;
    }

    public Vehicule setPrix(Double prix) {
        this.prix = prix;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [ID=%d, %s %s, Année=%s, Prix=%.2f]",
                getClass().getSimpleName(), id, marque, modele, anneeFabrication, prix);
    }
}