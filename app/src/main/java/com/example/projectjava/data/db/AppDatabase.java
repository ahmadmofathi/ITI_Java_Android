package com.example.projectjava.data.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {FavoriteMeal.class, WeeklyPlan.class}, version= 4)
public abstract class AppDatabase extends RoomDatabase {
    public abstract FavoriteDao favoriteDao();
    public abstract WeeklyPlanDao weeklyPlanDao();
}
