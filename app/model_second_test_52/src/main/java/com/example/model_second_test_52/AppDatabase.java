package com.example.model_second_test_52;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.net.ContentHandler;

@Database(entities = Concerte.class, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public abstract ConcerteDAO concerteDAO();

    public static AppDatabase getInstance(Context context) {
        if(instance==null){
            instance = Room.databaseBuilder(context.getApplicationContext(),AppDatabase.class , "concerte-db").allowMainThreadQueries().build();
        }
        return instance;
    }
}
