package com.example.projectjava.mvp.contract;

import com.example.projectjava.data.model.Meal;
import java.util.List;

public interface CategoryMealsContract {

    interface View {
        void showMeals(List<Meal> meals);
        void showError(String msg);
    }

    interface Presenter {
        void loadMeals(String category);
    }
}