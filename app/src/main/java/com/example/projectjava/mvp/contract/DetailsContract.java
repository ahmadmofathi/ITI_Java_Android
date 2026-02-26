package com.example.projectjava.mvp.contract;

import com.example.projectjava.data.model.Meal;

public interface DetailsContract {

    interface View {
        void showMeal(Meal meal);
        void showError(String message);
    }

    interface Presenter {
        void loadMeal(String mealId);
    }
}