package com.example.projectjava.data.db;

import android.content.Context;

import androidx.room.Room;

public class DatabaseClient {

    private static AppDatabase db;

    public static AppDatabase getInstance(Context context) {
        if (db == null) {
            db = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "meals_db"
            ).allowMainThreadQueries().fallbackToDestructiveMigration().build();
        }
        return db;
    }
}