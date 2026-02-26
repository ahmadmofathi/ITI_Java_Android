package com.example.projectjava.ui.category;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectjava.R;
import com.example.projectjava.data.model.Meal;
import com.example.projectjava.mvp.contract.CategoryMealsContract;
import com.example.projectjava.mvp.presenter.CategoryMealsPresenter;
import com.example.projectjava.ui.home.MealGridAdapter;

import java.util.List;

public class CategoryMealsActivity extends AppCompatActivity implements CategoryMealsContract.View {

    private CategoryMealsPresenter presenter;
    private RecyclerView recycler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_meals);

        recycler = findViewById(R.id.categoryMealsRecycler);
        recycler.setLayoutManager(new GridLayoutManager(this, 2));

        String category = getIntent().getStringExtra("CATEGORY");

        ((TextView)findViewById(R.id.title)).setText(category);

        presenter = new CategoryMealsPresenter(this);
        presenter.loadMeals(category);
    }

    @Override
    public void showMeals(List<Meal> meals) {
        recycler.setAdapter(new MealGridAdapter(meals, this));
    }

    @Override
    public void showError(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}