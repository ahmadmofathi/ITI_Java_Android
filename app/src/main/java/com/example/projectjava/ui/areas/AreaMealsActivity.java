package com.example.projectjava.ui.areas;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectjava.R;
import com.example.projectjava.data.repo.MealRepository;
import com.example.projectjava.ui.home.MealGridAdapter;
import com.example.projectjava.utils.FlagUtils;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class AreaMealsActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private TextView areaTitle, areaFlag;
    private MealRepository repo = new MealRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_area_meals);

        recycler = findViewById(R.id.recycler);
        areaTitle = findViewById(R.id.areaTitle);
        areaFlag = findViewById(R.id.areaFlag);

        recycler.setLayoutManager(new GridLayoutManager(this, 3));

        String area = getIntent().getStringExtra("AREA_NAME");

        areaTitle.setText(area);
        areaFlag.setText(FlagUtils.getFlag(area));

        repo.getMealsByArea(area)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(response -> {
                    recycler.setAdapter(
                            new MealGridAdapter(response.getMeals(), this));
                });
    }
}