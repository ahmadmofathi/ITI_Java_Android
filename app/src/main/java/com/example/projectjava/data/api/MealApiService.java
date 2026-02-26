package com.example.projectjava.data.api;


import com.example.projectjava.data.model.AreaResponse;
import com.example.projectjava.data.model.CategoryResponse;
import com.example.projectjava.data.model.MealResponse;

import io.reactivex.rxjava3.core.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MealApiService {
    @GET("random.php")
    Observable<MealResponse> getRandomMeal();
    @GET("categories.php")
    Observable<CategoryResponse> getCategories();
    @GET("search.php")
    Observable<MealResponse> searchMeal(@Query("s") String name);
    @GET("lookup.php")
    Observable<MealResponse> getMealById(@Query("i") String id);
    @GET("filter.php")
    Observable<MealResponse> getMealsByCategory(@Query("c") String category);
    @GET("list.php?a=list")
    Observable<AreaResponse> getAreas();
    @GET("filter.php")
    Observable<MealResponse> getMealsByArea(@Query("a") String area);
}
