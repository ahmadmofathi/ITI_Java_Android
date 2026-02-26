package com.example.projectjava.data.db;

import androidx.annotation.NonNull;
import androidx.room.Entity;

@Entity(
        tableName = "weekly_plan",
        primaryKeys = {"userId", "date"}
)
public class WeeklyPlan {

    @NonNull
    public String userId;

    @NonNull
    public String date;

    public String mealId;
    public String mealName;
    public String mealThumb;

    public WeeklyPlan(@NonNull String userId,
                      @NonNull String date,
                      String mealId,
                      String mealName,
                      String mealThumb) {
        this.userId = userId;
        this.date = date;
        this.mealId = mealId;
        this.mealName = mealName;
        this.mealThumb = mealThumb;
    }
}