package com.example.projectjava.data.model;

import com.example.projectjava.data.db.WeeklyPlan;

public class WeekDayItem {

    public String dayName;
    public String date;
    public WeeklyPlan plan;
    public boolean isToday;

    public WeekDayItem(String dayName, String date) {
        this.dayName = dayName;
        this.date = date;
    }
}