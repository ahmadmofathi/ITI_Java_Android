package com.example.projectjava.mvp.presenter;

import com.example.projectjava.data.repo.MealRepository;
import com.example.projectjava.mvp.contract.SearchContract;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class SearchPresenter implements SearchContract.Presenter {

    private SearchContract.View view;
    private MealRepository repo;

    public SearchPresenter(SearchContract.View view) {
        this.view = view;
        repo = new MealRepository();
    }

    @Override
    public void search(String query) {

        repo.searchMeal(query)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {

                    if (response != null &&
                            response.getMeals() != null &&
                            !response.getMeals().isEmpty()) {

                        view.showResults(response.getMeals());

                    } else {
                        view.showError("No meals found");
                    }

                }, throwable -> {
                    view.showError("Search failed");
                });
    }
}