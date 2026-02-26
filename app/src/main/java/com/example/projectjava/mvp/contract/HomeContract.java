package com.example.projectjava.mvp.contract;

import android.content.Context;

import com.example.projectjava.data.model.Area;
import com.example.projectjava.data.model.Meal;
import java.util.List;

public interface HomeContract {

    interface View {
        void showMeal(Meal meal);
        void showMealsGrid(List<Meal> meals);
        void showAreas(List<Area> areas);
        void showError(String message);
        Context getContext();
    }

    interface Presenter {
        void loadRandomMeal();
        void loadMealsGrid();
        void loadAreas();
    }
}