package com.example.model_second_test_52;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "concerte")
public class Concerte {
    @PrimaryKey
    private int id;
    private String artist;
    private String oras;
    private int locuri;
    private double pret;
    private boolean epuizat;

    public Concerte(int id, String artist, String oras, int locuri, double pret, boolean epuizat) {
        this.id = id;
        this.artist = artist;
        this.oras = oras;
        this.locuri = locuri;
        this.pret = pret;
        this.epuizat = epuizat;
    }

    @Override
    public String toString() {
        return "Concerte{" +
                "id=" + id +
                ", artist='" + artist + '\'' +
                ", oras='" + oras + '\'' +
                ", locuri=" + locuri +
                ", pret=" + pret +
                ", epuizat=" + epuizat +
                '}';
    }

    public String getArtist() {
        return artist;
    }

    public int getId() {
        return id;
    }

    public String getOras() {
        return oras;
    }

    public int getLocuri() {
        return locuri;
    }

    public double getPret() {
        return pret;
    }

    public boolean isEpuizat() {
        return epuizat;
    }
}
