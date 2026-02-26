package com.example.projectjava.mvp.presenter;

import com.example.projectjava.data.repo.MealRepository;
import com.example.projectjava.mvp.contract.DetailsContract;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class DetailsPresenter implements DetailsContract.Presenter {

    private DetailsContract.View view;
    private MealRepository repo;
    private CompositeDisposable disposable = new CompositeDisposable();

    public DetailsPresenter(DetailsContract.View view) {
        this.view = view;
        repo = new MealRepository();
    }

    @Override
    public void loadMeal(String id) {

        disposable.add(repo.getMealById(id)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {
                    view.showMeal(response.getMeals().get(0));
                }, throwable -> {
                    view.showError(throwable.getMessage());
                }));
    }
}
