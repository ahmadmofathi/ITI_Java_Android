package com.example.projectjava.mvp.contract;

import com.example.projectjava.data.model.Meal;
import java.util.List;

public interface SearchContract {

    interface View {
        void showResults(List<Meal> meals);
        void showError(String msg);
    }

    interface Presenter {
        void search(String query);
    }
}