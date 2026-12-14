package com.example.model_second_test_2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "prognoze")
public class Prognoa {
    @PrimaryKey
    @NotNull
    private int id;
    private String oras;
    private double temperaturaMinima;
    private double temperaturaMaxima;

    public Prognoa(@NotNull int id, String oras, double temperaturaMinima, double temperaturaMaxima) {
        this.id = id;
        this.oras = oras;
        this.temperaturaMinima = temperaturaMinima;
        this.temperaturaMaxima = temperaturaMaxima;
    }

    public int getId() {
        return id;
    }

    public String getOras() {
        return oras;
    }

    public double getTemperaturaMinima() {
        return temperaturaMinima;
    }

    public double getTemperaturaMaxima() {
        return temperaturaMaxima;
    }

    @Override
    public String toString() {
        return "Prognoa{" +
                "id=" + id +
                ", oras='" + oras + '\'' +
                ", temperaturaMinima=" + temperaturaMinima +
                ", temperaturaMaxima=" + temperaturaMaxima +
                '}';
    }
}
