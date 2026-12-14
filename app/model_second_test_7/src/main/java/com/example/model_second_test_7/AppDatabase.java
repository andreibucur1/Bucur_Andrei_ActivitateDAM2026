package com.example.model_second_test_7;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = Cursa.class, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;
    public abstract CursaDAO cursaDAO();

    public static AppDatabase getInstance(Context context) {
        if(instance==null){
            instance = Room.databaseBuilder(context, AppDatabase.class, "curse-db").allowMainThreadQueries().build();
        }
        return instance;
    }
}
