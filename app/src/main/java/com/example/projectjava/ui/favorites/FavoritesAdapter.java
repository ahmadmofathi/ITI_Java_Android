package com.example.projectjava.ui.favorites;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.projectjava.R;
import com.example.projectjava.data.db.FavoriteMeal;
import com.example.projectjava.ui.details.MealDetailsActivity;

import java.util.List;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.VH> {

    private List<FavoriteMeal> list;
    private Context context;

    public FavoritesAdapter(List<FavoriteMeal> list, Context context) {
        this.list = list;
        this.context = context;
    }

    class VH extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name;

        VH(View v) {
            super(v);
            image = v.findViewById(R.id.favImage);
            name = v.findViewById(R.id.favName);
        }
    }

    @Override
    public VH onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_favorite, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(VH h, int i) {

        FavoriteMeal meal = list.get(i);

        h.name.setText(meal.name);

        Glide.with(context)
                .load(meal.thumb)
                .into(h.image);

        h.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, MealDetailsActivity.class);
            intent.putExtra("MEAL_ID", meal.idMeal);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}