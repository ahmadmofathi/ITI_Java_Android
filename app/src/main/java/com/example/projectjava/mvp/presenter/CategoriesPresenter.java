package com.example.projectjava.mvp.presenter;

import com.example.projectjava.data.repo.MealRepository;
import com.example.projectjava.mvp.contract.CategoriesContract;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class CategoriesPresenter implements CategoriesContract.Presenter {
    private CategoriesContract.View view;
    private MealRepository repo;
    private CompositeDisposable disposable = new CompositeDisposable();

    public CategoriesPresenter(CategoriesContract.View view) {
        this.view = view;
        repo = new MealRepository();
    }
    @Override
    public void loadCategories() {
        disposable.add(repo.getCategories()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {
                            view.showCategories(response.getCategories());
                        }, throwable -> {
                            view.showError(throwable.getMessage());
                        }));
    }
}
