package com.example.model_second_test_1;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface OrasDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void Insert(Oras oras);

    @Update
    void Update(Oras oras);

    @Delete
    void Delete(Oras oras);

    @Query("SELECT * FROM orase")
    List<Oras> getAll();

    @Query("SELECT * FROM orase WHERE nume = :nume LIMIT 1")
    Oras getByNume(String nume);

}
