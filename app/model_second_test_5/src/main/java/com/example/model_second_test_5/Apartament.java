package com.example.model_second_test_5;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "apartamente")
public class Apartament {
    @PrimaryKey
    private int id;
    private String adresa;
    private String zona;
    private int camere;
    private double pret;
    private boolean mobilat;

    public Apartament(String adresa, int id, String zona, int camere, double pret, boolean mobilat) {
        this.adresa = adresa;
        this.id = id;
        this.zona = zona;
        this.camere = camere;
        this.pret = pret;
        this.mobilat = mobilat;
    }

    @Override
    public String toString() {
        return "Apartament{" +
                "id=" + id +
                ", adresa='" + adresa + '\'' +
                ", zona='" + zona + '\'' +
                ", camere=" + camere +
                ", pret=" + pret +
                ", mobilat=" + mobilat +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getAdresa() {
        return adresa;
    }

    public String getZona() {
        return zona;
    }

    public int getCamere() {
        return camere;
    }

    public double getPret() {
        return pret;
    }

    public boolean isMobilat() {
        return mobilat;
    }
}
