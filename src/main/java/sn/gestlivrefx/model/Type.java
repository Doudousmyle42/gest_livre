package sn.gestlivrefx.model;

public class Type {
    private int id;
    private String nom;

    public Type(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    // Getters setters et toString pour l'affichage dans le ComboBox
    public int getId() { return id; }
    public String getnom() { return nom; }

    public void setId(int id) { this.id = id; }
    public void setnom(String nom) { this.nom = nom; }

    @Override
    public String toString() { return nom; }
}