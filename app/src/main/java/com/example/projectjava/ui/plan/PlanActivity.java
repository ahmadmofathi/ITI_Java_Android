package com.example.projectjava.ui.plan;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projectjava.R;
import com.example.projectjava.data.db.DatabaseClient;
import com.example.projectjava.data.db.WeeklyPlan;
import com.example.projectjava.data.model.WeekDayItem;
import com.example.projectjava.ui.home.WeekAdapter;
import com.example.projectjava.utils.SessionManager;
import com.google.firebase.auth.FirebaseAuth;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PlanActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private String userId;
    private int weekOffset = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan);

        recycler = findViewById(R.id.weekRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        userId = SessionManager.getUserId();
        Button next = findViewById(R.id.nextWeekBtn);
        Button prev = findViewById(R.id.prevWeekBtn);

        next.setOnClickListener(v -> {
            weekOffset++;
            loadWeek();
        });

        prev.setOnClickListener(v -> {
            weekOffset--;
            loadWeek();
        });
        loadWeek();
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadWeek();
    }

    private void loadWeek() {

        List<WeekDayItem> weekList = new ArrayList<>();

        Calendar calendar = Calendar.getInstance();
        calendar.setFirstDayOfWeek(Calendar.MONDAY);
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);

        calendar.add(Calendar.WEEK_OF_YEAR, weekOffset);

        SimpleDateFormat dateFormat =
                new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        String today =
                new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                        .format(new Date());

        String[] days =
                {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};

        for (int i = 0; i < 7; i++) {

            String date = dateFormat.format(calendar.getTime());

            WeekDayItem item = new WeekDayItem(days[i], date);

            item.isToday = date.equals(today);

            WeeklyPlan plan =
                    DatabaseClient.getInstance(this)
                            .weeklyPlanDao()
                            .getPlanForDate(userId, date);

            item.plan = plan;

            weekList.add(item);

            calendar.add(Calendar.DAY_OF_WEEK, 1);
        }

        recycler.setAdapter(new WeekAdapter(weekList, this, userId));
    }
}