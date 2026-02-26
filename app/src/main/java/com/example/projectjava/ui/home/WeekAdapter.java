package com.example.projectjava.ui.home;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.projectjava.R;
import com.example.projectjava.data.db.DatabaseClient;
import com.example.projectjava.data.model.WeekDayItem;
import com.example.projectjava.ui.details.MealDetailsActivity;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

import io.reactivex.rxjava3.annotations.NonNull;

public class WeekAdapter extends RecyclerView.Adapter<WeekAdapter.ViewHolder> {

    private List<WeekDayItem> list;
    private Context context;
    private String userId;

    public WeekAdapter(List<WeekDayItem> list, Context context, String userId) {
        this.list = list;
        this.context = context;
        this.userId = userId;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_week_day, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        WeekDayItem item = list.get(position);

        holder.dayName.setText(item.dayName);
        holder.dayDate.setText(item.date);

        if (item.isToday) {
            holder.dayCard.setStrokeWidth(4);
            holder.dayCard.setStrokeColor(
                    ContextCompat.getColor(context, R.color.brandPrimary));
        } else {
            holder.dayCard.setStrokeWidth(0);
        }

        if (item.plan != null) {

            holder.mealName.setText(item.plan.mealName);

            holder.mealImage.setVisibility(View.VISIBLE);

            Glide.with(context)
                    .load(item.plan.mealThumb)
                    .into(holder.mealImage);

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(context, MealDetailsActivity.class);
                intent.putExtra("MEAL_ID", item.plan.mealId);
                context.startActivity(intent);
            });

            holder.removeBtn.setVisibility(View.VISIBLE);

        } else {

            holder.mealName.setText("No meal planned");
            holder.mealImage.setVisibility(View.GONE);
            holder.removeBtn.setVisibility(View.GONE);
            holder.itemView.setOnClickListener(null);
        }

        holder.removeBtn.setOnClickListener(v -> {

            new com.google.android.material.dialog.MaterialAlertDialogBuilder(context)
                    .setTitle("Remove Planned Meal")
                    .setMessage("Remove \"" + item.plan.mealName + "\" from "
                            + item.dayName + " (" + item.date + ")?")
                    .setCancelable(true)
                    .setPositiveButton("Remove", (dialog, which) -> {

                        DatabaseClient.getInstance(context)
                                .weeklyPlanDao()
                                .deleteByDate(userId, item.date);

                        item.plan = null;
                        notifyItemChanged(position);

                    })
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView dayName, dayDate, mealName;
        ImageView mealImage;
        ImageButton removeBtn;
        MaterialCardView dayCard;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            dayCard = itemView.findViewById(R.id.dayCard);
            dayName = itemView.findViewById(R.id.dayName);
            dayDate = itemView.findViewById(R.id.dayDate);
            mealName = itemView.findViewById(R.id.mealName);
            mealImage = itemView.findViewById(R.id.mealImage);
            removeBtn = itemView.findViewById(R.id.removeBtn);
        }
    }
}