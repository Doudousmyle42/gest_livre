package sn.gestlivrefx.model;

public class Livre {
    private int id;
    private String isbn, auteur, titre;
    private int nbPages, anneePub;
    private String typeName; // Pour l'affichage dans le tableau

    // Constructeur par defaut
    public Livre() {}

    // Constructeur complet
    public Livre(int id, String isbn, String auteur, String titre, int nbPages, int anneePub, String typeName) {
        this.id = id;
        this.isbn = isbn;
        this.auteur = auteur;
        this.titre = titre;
        this.nbPages = nbPages;
        this.anneePub = anneePub;
        this.typeName = typeName;
    }

    // Constructeur sans id
    public Livre(String isbn, String auteur, String titre, int nbPages, int anneePub, String typeName) {
        this.isbn = isbn;
        this.auteur = auteur;
        this.titre = titre;
        this.nbPages = nbPages;
        this.anneePub = anneePub;
        this.typeName = typeName;
    }

    // Getters indispensables pour le TableView
    public int getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getAuteur() { return auteur; }
    public String getTitre() { return titre; }
    public int getNbPages() { return nbPages; }
    public int getAnneePub() { return anneePub; }
    public String getTypeName() { return typeName; }

    //setter parce que je veux

    public void setId(int id) {
        this.id = id;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }

    public void setAnneePub(int anneePub) {
        this.anneePub = anneePub;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "id=" + id +
                ", isbn='" + isbn + '\'' +
                ", auteur='" + auteur + '\'' +
                ", titre='" + titre + '\'' +
                ", nbPages=" + nbPages +
                ", anneePub=" + anneePub +
                ", typeName='" + typeName + '\'' +
                '}';
    }
}
