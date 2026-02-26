package com.example.projectjava.data.repo;


import com.example.projectjava.data.api.MealApiService;
import com.example.projectjava.data.api.RetrofitClient;
import com.example.projectjava.data.model.AreaResponse;
import com.example.projectjava.data.model.CategoryResponse;
import com.example.projectjava.data.model.MealResponse;

import io.reactivex.rxjava3.core.Observable;

public class MealRepository {
    private MealApiService api;
    public MealRepository(){
        api = RetrofitClient.getApi();
    }

    public Observable<MealResponse> getRandomMeal(){
        return api.getRandomMeal();
    }
    public Observable<CategoryResponse> getCategories(){
        return api.getCategories();
    }
    public Observable<MealResponse> searchMeal(String name){
        return api.searchMeal(name);
    }
    public Observable<MealResponse> getMealById(String id){
        return api.getMealById(id);
    }
    public Observable<MealResponse> getMealsByCategory(String category) {
        return api.getMealsByCategory(category);
    }
    public Observable<AreaResponse> getAreas() {
        return api.getAreas();
    }
    public Observable<MealResponse> getMealsByArea(String area) {
        return api.getMealsByArea(area);
    }
}