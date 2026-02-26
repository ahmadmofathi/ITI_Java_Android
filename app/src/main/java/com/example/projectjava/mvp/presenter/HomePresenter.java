package com.example.projectjava.mvp.presenter;

import com.example.projectjava.data.model.Meal;
import com.example.projectjava.data.model.MealResponse;
import com.example.projectjava.data.repo.MealRepository;
import com.example.projectjava.mvp.contract.HomeContract;
import com.example.projectjava.utils.DailyMealManager;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class HomePresenter implements HomeContract.Presenter {

    private HomeContract.View view;
    private MealRepository repo;
    private CompositeDisposable disposable = new CompositeDisposable();

    public HomePresenter(HomeContract.View view) {
        this.view = view;
        repo = new MealRepository();
    }

    @Override
    public void loadRandomMeal() {

        Meal savedMeal = DailyMealManager.getSavedMeal(view.getContext());

        if (savedMeal != null) {
            view.showMeal(savedMeal);
            return;
        }

        disposable.add(repo.getRandomMeal()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {

                            Meal meal = response.getMeals().get(0);

                            DailyMealManager.saveMeal(view.getContext(), meal);

                            view.showMeal(meal);

                        }, throwable -> {
                            view.showError(throwable.getMessage());
                        }
                ));
    }

    @Override
    public void loadAreas() {
        disposable.add(repo.getAreas()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {
                    view.showAreas(response.getMeals());
                }, throwable -> {
                    view.showError(throwable.getMessage());
                }));
    }

    @Override
    public void loadMealsGrid() {

        List<Observable<MealResponse>> calls = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            calls.add(repo.getRandomMeal());
        }

        disposable.add(
                Observable.zip(calls, objects -> {

                            List<Meal> list = new ArrayList<>();

                            for (Object obj : objects) {
                                MealResponse res = (MealResponse) obj;
                                list.add(res.getMeals().get(0));
                            }

                            return list;
                        })
                        .subscribeOn(Schedulers.io())
                        .observeOn(AndroidSchedulers.mainThread())
                        .subscribe(list -> view.showMealsGrid(list),
                                throwable -> view.showError(throwable.getMessage()))
        );
    }
}