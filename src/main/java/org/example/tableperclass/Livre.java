package org.example.tableperclass;

import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

@Entity
@Table(name = "livres")
public class Livre extends Produit {

    @NotBlank(message = "Auteur requis")
    private String auteur;

    @NotBlank(message = "ISBN requis")
    private String isbn;

    @Positive
    private Integer nombrePages;

    private String editeur;

    public Livre() {
        super();
    }

    public Livre(String nom, Double prix, String description, String auteur,
                 String isbn, Integer nombrePages, String editeur) {
        super(nom, prix, description);
        this.auteur = auteur;
        this.isbn = isbn;
        this.nombrePages = nombrePages;
        this.editeur = editeur;
    }

    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }
    public Integer getNombrePages() { return nombrePages; }
    public String getEditeur() { return editeur; }

    public Livre setAuteur(String auteur) {
        this.auteur = auteur;
        return this;
    }

    public Livre setIsbn(String isbn) {
        this.isbn = isbn;
        return this;
    }

    public Livre setNombrePages(Integer nombrePages) {
        this.nombrePages = nombrePages;
        return this;
    }

    public Livre setEditeur(String editeur) {
        this.editeur = editeur;
        return this;
    }

    @Override
    public String toString() {
        return String.format("%s [Auteur=%s, ISBN=%s, Pages=%d]",
                super.toString(), auteur, isbn, nombrePages);
    }
}