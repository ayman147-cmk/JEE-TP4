package org.example.tableperclass;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

@Entity
@Table(name = "electroniques")
public class Electronique extends Produit {

    @NotBlank(message = "Marque requise")
    private String marque;

    @NotBlank(message = "Modèle requis")
    private String modele;

    @Positive
    private Integer garantieMois;

    private String caracteristiques;

    public Electronique() {
        super();
    }

    public Electronique(String nom, Double prix, String description, String marque,
                        String modele, Integer garantieMois, String caracteristiques) {
        super(nom, prix, description);
        this.marque = marque;
        this.modele = modele;
        this.garantieMois = garantieMois;
        this.caracteristiques = caracteristiques;
    }

    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public Integer getGarantieMois() { return garantieMois; }
    public String getCaracteristiques() { return caracteristiques; }

    public Electronique setMarque(String marque) {
        this.marque = marque;
        return this;
    }

    public Electronique setModele(String modele) {
        this.modele = modele;
        return this;
    }

    public Electronique setGarantieMois(Integer garantieMois) {
        this.garantieMois = garantieMois;
        return this;
    }

    public Electronique setCaracteristiques(String caracteristiques) {
        this.caracteristiques = caracteristiques;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [Marque=%s, Modèle=%s, Garantie=%d mois]",
                super.toString(), marque, modele, garantieMois);
    }
}