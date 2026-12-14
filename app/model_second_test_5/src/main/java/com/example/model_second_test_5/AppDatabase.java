package com.example.model_second_test_5;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
@Database(entities = Apartament.class, version = 1)
public abstract class AppDatabase extends RoomDatabase{
    private static AppDatabase instance;
    public abstract ApartamentDAO apartamentDAO();

    public static AppDatabase getInstance(Context context) {
        if(instance==null){
            instance = Room.databaseBuilder(context.getApplicationContext(), AppDatabase.class , "apartamente-db").allowMainThreadQueries().build();
        }
        return instance;
    }
}
