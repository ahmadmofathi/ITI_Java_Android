package com.example.projectjava.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorites")
public class FavoriteMeal {

    @PrimaryKey
    @NonNull
    public String idMeal;

    public String name;
    public String thumb;
    public String userId;

    public FavoriteMeal(String idMeal, String name, String thumb, String userId) {
        this.idMeal = idMeal;
        this.name = name;
        this.thumb = thumb;
        this.userId = userId;
    }
}