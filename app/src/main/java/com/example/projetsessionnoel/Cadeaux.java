package com.example.projetsessionnoel;

public class Cadeaux {
    private String user;
    private String type;
    private String nom;
    private String desc;
    private double prix;

    public Cadeaux(String user, String type, String nom, String desc, double prix) {
        this.user = user;
        this.type = type;
        this.nom = nom;
        this.desc = desc;
        this.prix = prix;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}
