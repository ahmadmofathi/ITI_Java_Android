package com.example.projectjava.mvp.presenter;

import com.example.projectjava.data.repo.MealRepository;
import com.example.projectjava.mvp.contract.CategoryMealsContract;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class CategoryMealsPresenter implements CategoryMealsContract.Presenter {

    private CategoryMealsContract.View view;
    private MealRepository repo;

    public CategoryMealsPresenter(CategoryMealsContract.View view) {
        this.view = view;
        repo = new MealRepository();
    }

    @Override
    public void loadMeals(String category) {

        repo.getMealsByCategory(category)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {
                    view.showMeals(response.getMeals());
                }, throwable -> {
                    view.showError(throwable.getMessage());
                });
    }
}