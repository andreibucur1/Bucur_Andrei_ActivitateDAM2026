package com.example.model_second_test_1;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "orase")
public class Oras {
    @PrimaryKey
    @NotNull
    private String key;

    private String nume;
    private String tara;
    private int rank;

    public Oras(String key, String nume, String tara, int rank) {
        this.key = key;
        this.nume = nume;
        this.tara = tara;
        this.rank = rank;
    }

    public String getKey() {
        return key;
    }

    public String getNume() {
        return nume;
    }

    public String getTara() {
        return tara;
    }

    public int getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return "Oras{" +
                "key='" + key + '\'' +
                ", nume='" + nume + '\'' +
                ", tara='" + tara + '\'' +
                ", rank=" + rank +
                '}';
    }
}
