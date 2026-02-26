package com.example.projectjava.data.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FavoriteMeal meal);
    @Query("DELETE FROM favorites WHERE idMeal = :id AND userId = :userId")
    void deleteByMealId(String id, String userId);
    @Query("SELECT * FROM favorites WHERE userId = :userId")
    List<FavoriteMeal> getAll(String userId);

    @Query("SELECT COUNT(*) FROM favorites WHERE idMeal = :id AND userId = :userId")
    int isFavorite(String id, String userId);
}
