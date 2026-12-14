package com.example.model_second_test_7;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "curse")
public class Cursa {
    @PrimaryKey
    private int id;
    private String destinatie;
    private String companie;
    private int durata;
    private double pret;
    private boolean directa;

    @Override
    public String toString() {
        return "Cursa{" +
                "id=" + id +
                ", destinatie='" + destinatie + '\'' +
                ", companie='" + companie + '\'' +
                ", durata=" + durata +
                ", pret=" + pret +
                ", directa=" + directa +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getDestinatie() {
        return destinatie;
    }

    public String getCompanie() {
        return companie;
    }

    public int getDurata() {
        return durata;
    }

    public double getPret() {
        return pret;
    }

    public boolean isDirecta() {
        return directa;
    }

    public Cursa(int id, String destinatie, String companie, int durata, double pret, boolean directa) {
        this.id = id;
        this.destinatie = destinatie;
        this.companie = companie;
        this.durata = durata;
        this.pret = pret;
        this.directa = directa;
    }
}
