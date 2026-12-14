package com.example.model_second_test_52;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ConcerteDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Concerte c);

    @Query("SELECT * FROM concerte WHERE artist = :nume")
    List<Concerte> getConcertArtist(String nume);

    @Query("SELECT * FROM concerte")
    List<Concerte> getAll();
}
