package com.example.model_second_test_2;

import static androidx.room.OnConflictStrategy.REPLACE;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public abstract interface PrognozaDAO {

    @Insert(onConflict = REPLACE)
    void Insert(Prognoa p);

    @Delete()
    void Delete(Prognoa p);


    @Query("SELECT COUNT(*) FROM prognoze WHERE temperaturaMaxima > :t")
    int getGreaterTempThan(double t);

    @Query("SELECT * FROM prognoze")
    List<Prognoa> getAll();
}
