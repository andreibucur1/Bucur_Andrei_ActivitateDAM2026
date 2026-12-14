package com.example.model_second_test_7;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Dao
public interface CursaDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Cursa c);

    @Query("UPDATE curse SET pret = pret*1.1")
    void update();

    @Query("SELECT * FROM curse WHERE directa = true")
    List<Cursa> getAllDirecte();

    @Query("SELECT * FROM curse")
    List<Cursa> getAll();
}
