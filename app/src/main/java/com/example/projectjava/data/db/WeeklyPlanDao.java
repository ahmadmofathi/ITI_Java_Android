package com.example.projectjava.data.db;

import androidx.room.*;

import java.util.List;

@Dao
public interface WeeklyPlanDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(WeeklyPlan plan);

    @Query("SELECT * FROM weekly_plan WHERE userId = :userId AND date BETWEEN :start AND :end")
    List<WeeklyPlan> getWeekPlan(String userId, String start, String end);

    @Query("DELETE FROM weekly_plan WHERE userId = :userId AND date = :date")
    void deleteByDate(String userId, String date);

    @Query("SELECT * FROM weekly_plan WHERE userId = :userId AND date = :date LIMIT 1")
    WeeklyPlan getPlanForDate(String userId, String date);
}