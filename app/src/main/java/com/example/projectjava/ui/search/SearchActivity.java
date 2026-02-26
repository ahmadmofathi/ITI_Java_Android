package com.example.projectjava.ui.search;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectjava.R;
import com.example.projectjava.data.model.Meal;
import com.example.projectjava.mvp.contract.SearchContract;
import com.example.projectjava.mvp.presenter.SearchPresenter;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class SearchActivity extends AppCompatActivity implements SearchContract.View {

    private SearchPresenter presenter;
    private RecyclerView recycler;
    private EditText input;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        input = findViewById(R.id.searchInput);
        recycler = findViewById(R.id.searchRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        presenter = new SearchPresenter(this);

        input.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s,int start,int count,int after){}
            @Override public void onTextChanged(CharSequence s,int start,int before,int count){
                presenter.search(s.toString());
            }
            @Override public void afterTextChanged(Editable s){}
        });
    }
    @Override
    public void showResults(List<Meal> meals) {
        recycler.setAdapter(new SearchAdapter(meals, this));
    }

    @Override
    public void showError(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}