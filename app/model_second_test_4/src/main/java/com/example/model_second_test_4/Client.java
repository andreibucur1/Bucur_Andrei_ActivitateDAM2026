package com.example.model_second_test_4;


import androidx.room.Database;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "clienti")
public class Client {
    @PrimaryKey
    private int id;
    private String nume;
    private String oras;
    private int varsta;
    private double sold;
    private boolean activ;

    public Client(int id, String nume, String oras, int varsta, double sold, boolean activ) {
        this.id = id;
        this.nume = nume;
        this.oras = oras;
        this.varsta = varsta;
        this.sold = sold;
        this.activ = activ;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", oras='" + oras + '\'' +
                ", varsta=" + varsta +
                ", sold=" + sold +
                ", activ=" + activ +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getOras() {
        return oras;
    }

    public int getVarsta() {
        return varsta;
    }

    public double getSold() {
        return sold;
    }

    public boolean isActiv() {
        return activ;
    }
}
