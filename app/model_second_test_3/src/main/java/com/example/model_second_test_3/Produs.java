package com.example.model_second_test_3;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class Produs implements Parcelable {
    private int id;
    private String denumire;
    private String categorie;
    private double pret;
    private boolean inStoc;
    private List<String> etichete;

    public Produs(int id, String denumire, String categorie, double pret, boolean inStoc, List<String> etichete) {
        this.id = id;
        this.denumire = denumire;
        this.categorie = categorie;
        this.pret = pret;
        this.inStoc = inStoc;
        if (etichete == null) {
            this.etichete = new ArrayList<>();
        } else {
            this.etichete = etichete;
        }
    }

    protected Produs(Parcel in) {
        id = in.readInt();
        denumire = in.readString();
        categorie = in.readString();
        pret = in.readDouble();
        inStoc = in.readByte() != 0;
        etichete = in.createStringArrayList();
    }

    public static final Creator<Produs> CREATOR = new Creator<Produs>() {
        @Override
        public Produs createFromParcel(Parcel in) {
            return new Produs(in);
        }

        @Override
        public Produs[] newArray(int size) {
            return new Produs[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(denumire);
        dest.writeString(categorie);
        dest.writeDouble(pret);
        dest.writeByte((byte) (inStoc ? 1 : 0));
        dest.writeStringList(etichete);
    }

    public int getId() {
        return id;
    }

    public String getDenumire() {
        return denumire;
    }

    public String getCategorie() {
        return categorie;
    }

    public double getPret() {
        return pret;
    }

    public boolean isInStoc() {
        return inStoc;
    }

    public List<String> getEtichete() {
        return etichete;
    }

    @Override
    public String toString() {
        return "Produs{" +
                "id=" + id +
                ", denumire='" + denumire + '\'' +
                ", categorie='" + categorie + '\'' +
                ", pret=" + pret +
                ", inStoc=" + inStoc +
                ", etichete=" + etichete +
                '}';
    }
}
