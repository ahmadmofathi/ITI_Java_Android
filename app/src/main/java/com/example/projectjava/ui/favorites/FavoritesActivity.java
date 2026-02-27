package com.example.projectjava.ui.favorites;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectjava.R;
import com.example.projectjava.data.db.DatabaseClient;
import com.example.projectjava.data.db.FavoriteMeal;
import com.example.projectjava.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    RecyclerView recycler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        recycler = findViewById(R.id.favoritesRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }
    private void loadFavorites() {
        String userId = SessionManager.getUserId();
        List<FavoriteMeal> list =
                DatabaseClient.getInstance(this)
                        .favoriteDao()
                        .getAll(userId);

        recycler.setAdapter(new FavoritesAdapter(list, this));
        LinearLayout emptyState = findViewById(R.id.emptyStateContainer);

        if (list.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recycler.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recycler.setVisibility(View.VISIBLE);
        }
    }
}