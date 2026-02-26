package com.example.projectjava.mvp.contract;

import com.example.projectjava.data.model.Meal;
import java.util.List;

public interface HomeContract {

    interface View {
        void showMeal(Meal meal);
        void showMealsGrid(List<Meal> meals);
        void showError(String message);
    }

    interface Presenter {
        void loadRandomMeal();
        void loadMealsGrid();
    }
}