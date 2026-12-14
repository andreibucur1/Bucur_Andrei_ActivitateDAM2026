package com.example.model_second_test_4;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ClientDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void Insert(Client c);

    @Query("SELECT * FROM clienti WHERE sold > :sold")
    List<Client> getSoldMaiMare(double sold);

    @Query("SELECT * FROM clienti")
    List<Client> getAll();

}
