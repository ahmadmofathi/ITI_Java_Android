package com.example.projectjava.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.projectjava.data.model.Meal;
import com.google.firebase.auth.FirebaseAuth;
import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DailyMealManager {

    private static String getPrefName() {
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        return "daily_meal_" + uid;
    }
    private static final String KEY_DATE = "saved_date";
    private static final String KEY_MEAL = "saved_meal";

    public static void saveMeal(Context context, Meal meal) {

        SharedPreferences prefs =
                context.getSharedPreferences(getPrefName(), Context.MODE_PRIVATE);

        String today = getTodayDate();

        prefs.edit()
                .putString(KEY_DATE, today)
                .putString(KEY_MEAL, new Gson().toJson(meal))
                .apply();
    }

    public static Meal getSavedMeal(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(getPrefName(), Context.MODE_PRIVATE);

        String savedDate = prefs.getString(KEY_DATE, null);

        if (savedDate == null || !savedDate.equals(getTodayDate())) {
            return null;
        }

        String mealJson = prefs.getString(KEY_MEAL, null);
        if (mealJson == null) return null;

        return new Gson().fromJson(mealJson, Meal.class);
    }

    private static String getTodayDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());
    }
}