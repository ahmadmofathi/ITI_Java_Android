package com.example.projectjava.mvp.contract;

import com.example.projectjava.data.model.Category;

import java.util.List;

public interface CategoriesContract {
    interface View{
        void showCategories(List<Category> categories);
        void showError(String message);
    }
    interface Presenter{
        void loadCategories();
    }
}
