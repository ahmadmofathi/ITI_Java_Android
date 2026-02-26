package com.example.projectjava.ui.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.projectjava.R;
import com.example.projectjava.data.model.Area;
import com.example.projectjava.data.model.Category;
import com.example.projectjava.data.model.Meal;
import com.example.projectjava.mvp.contract.CategoriesContract;
import com.example.projectjava.mvp.contract.HomeContract;
import com.example.projectjava.mvp.presenter.CategoriesPresenter;
import com.example.projectjava.mvp.presenter.HomePresenter;
import com.example.projectjava.ui.auth.LoginActivity;
import com.example.projectjava.ui.details.MealDetailsActivity;
import com.example.projectjava.ui.favorites.FavoritesActivity;
import com.example.projectjava.ui.plan.PlanActivity;
import com.example.projectjava.ui.search.SearchActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.List;

public class HomeActivity extends AppCompatActivity
        implements HomeContract.View, CategoriesContract.View {

    private HomePresenter homePresenter;
    private CategoriesPresenter categoriesPresenter;
    private RecyclerView mealsGrid,areasRecycler;
    private ImageView mealImage;
    private TextView mealName;
    private RecyclerView recycler;

    private Meal currentMeal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Views
        mealImage = findViewById(R.id.mealImage);
        mealName = findViewById(R.id.mealName);
        recycler = findViewById(R.id.categoriesRecycler);
        areasRecycler = findViewById(R.id.areasRecycler);

        TextView userInitial = findViewById(R.id.userInitial);
        MaterialCardView userBadge = findViewById(R.id.userBadge);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if (user != null && user.getEmail() != null) {

            String email = user.getEmail().trim();

            // First letter uppercase
            String initial = email.substring(0, 1).toUpperCase();

            userInitial.setText(initial);
        }

        areasRecycler.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        recycler.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        // Presenters
        homePresenter = new HomePresenter(this);
        categoriesPresenter = new CategoriesPresenter(this);

        // Load data
        homePresenter.loadRandomMeal();
        categoriesPresenter.loadCategories();
        homePresenter.loadAreas();
        //Meals Grid
        mealsGrid = findViewById(R.id.mealsGrid);
        mealsGrid.setLayoutManager(new GridLayoutManager(this, 3));
        mealsGrid.setNestedScrollingEnabled(false);
        mealsGrid.setHasFixedSize(false);
        homePresenter.loadMealsGrid();

        // Click listener
        mealImage.setOnClickListener(v -> {
            if (currentMeal != null) {
                Intent intent = new Intent(this, MealDetailsActivity.class);
                intent.putExtra("MEAL_ID", currentMeal.getIdMeal());
                startActivity(intent);
            }
        });

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                return true;
            }

            else if (item.getItemId() == R.id.nav_search) {
                startActivity(new Intent(this, SearchActivity.class));
                return true;
            }

            else if (item.getItemId() == R.id.nav_favorites) {
                startActivity(new Intent(this, FavoritesActivity.class));
                return true;
            }
            else if (item.getItemId() == R.id.nav_plan) {
                startActivity(new Intent(this, PlanActivity.class));
                return true;
            }

            else if (item.getItemId() == R.id.nav_logout) {

                showLogoutConfirmation();

                return true;
            }

            return false;
        });
    }
    @Override
    protected void onResume() {
        super.onResume();

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setSelectedItemId(R.id.nav_home);
    }
    @Override
    public Context getContext() {
        return this;
    }
    @Override
    public void showMeal(Meal meal) {

        currentMeal = meal;

        mealName.setText(meal.getStrMeal());

        Glide.with(this)
                .load(meal.getStrMealThumb())
                .into(mealImage);
    }
    @Override
    public void showMealsGrid(List<Meal> meals) {
        mealsGrid.setAdapter(new MealGridAdapter(meals, this));
    }

    @Override
    public void showCategories(List<Category> categories) {
        recycler.setAdapter(new CategoryAdapter(categories, this));
    }
    @Override
    public void showAreas(List<Area> areas) {
        areasRecycler.setAdapter(new AreaAdapter(areas, this));
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void showLogoutConfirmation() {

        new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setCancelable(true)
                .setPositiveButton("Logout", (dialog, which) -> {

                    FirebaseAuth.getInstance().signOut();

                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();

                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .show();
    }
}