package com.example.model_second_test_5;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ApartamentDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void Insert(Apartament a);

    @Query("SELECT * FROM apartamente")
    List<Apartament> getAll();

    @Query("SELECT * FROM apartamente WHERE zona = 'Centru' AND pret < 200000")
    List<Apartament> getApartamenteConditie();

    @Query("UPDATE apartamente SET mobilat = 0")
    void updateazaDupaConditie();

}
