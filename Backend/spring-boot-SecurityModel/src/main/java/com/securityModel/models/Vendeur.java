package com.securityModel.models;

import jakarta.persistence.Entity;

@Entity

public class Vendeur extends User{
    private String matricule;
    private String specialite;

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public Vendeur() {
    }
}
