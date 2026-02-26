package com.example.projectjava.ui.home;

import android.content.Context;
import android.content.Intent;
import android.view.*;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectjava.R;
import com.example.projectjava.data.model.Area;
import com.example.projectjava.ui.areas.AreaMealsActivity;
import com.example.projectjava.utils.FlagUtils;

import java.util.List;

public class AreaAdapter extends RecyclerView.Adapter<AreaAdapter.ViewHolder> {

    private List<Area> list;
    private Context context;

    public AreaAdapter(List<Area> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_area, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Area area = list.get(position);

        holder.name.setText(area.getStrArea());
        holder.flag.setText(FlagUtils.getFlag(area.getStrArea()));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AreaMealsActivity.class);
            intent.putExtra("AREA_NAME", area.getStrArea());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, flag;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.areaName);
            flag = itemView.findViewById(R.id.areaFlag);
        }
    }
}