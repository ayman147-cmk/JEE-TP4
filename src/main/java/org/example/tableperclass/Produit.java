package org.example.tableperclass;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected Long id;

    @NotBlank(message = "Nom requis")
    protected String nom;

    @NotNull(message = "Prix requis")
    @Positive
    protected Double prix;

    protected String description;

    @Column(updatable = false)
    protected LocalDateTime dateCreation;

    protected Produit() {}

    protected Produit(String nom, Double prix, String description) {
        this.nom = nom;
        this.prix = prix;
        this.description = description;
    }

    @PrePersist
    protected void onPrePersist() {
        if (this.dateCreation == null) {
            this.dateCreation = LocalDateTime.now();
        }
    }

    public Long getId() { return id; }
    public String getNom() { return nom; }
    public Double getPrix() { return prix; }
    public String getDescription() { return description; }
    public LocalDateTime getDateCreation() { return dateCreation; }

    public Produit setNom(String nom) {
        this.nom = nom;
        return this;
    }

    public Produit setPrix(Double prix) {
        this.prix = prix;
        return this;
    }

    public Produit setDescription(String description) {
        this.description = description;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [ID=%d, Nom=%s, Prix=%.2f]",
                getClass().getSimpleName(), id, nom, prix);
    }
}