package com.example.projectjava.ui.details;

import static android.content.ContentValues.TAG;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.LinearLayout;

import com.example.projectjava.data.db.DatabaseClient;
import com.example.projectjava.data.db.FavoriteMeal;
import com.example.projectjava.data.db.WeeklyPlan;
import com.example.projectjava.utils.FlagUtils;
import com.example.projectjava.utils.SessionManager;
import com.example.projectjava.utils.YouTubeUtils;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.auth.FirebaseAuth;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;

import com.bumptech.glide.Glide;
import com.example.projectjava.R;
import com.example.projectjava.data.model.Meal;
import com.example.projectjava.mvp.contract.DetailsContract;
import com.example.projectjava.mvp.presenter.DetailsPresenter;

import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.util.Calendar;
import java.text.SimpleDateFormat;
import java.util.Locale;

import java.lang.reflect.Field;

import io.reactivex.rxjava3.annotations.NonNull;

public class MealDetailsActivity extends AppCompatActivity implements DetailsContract.View {

    private ImageView image;
    private TextView name, area, instructions, areaFlag;
    private DetailsPresenter presenter;
    private LinearLayout ingredientsContainer;
    private WebView youtubeWebView;
    private MaterialCardView cardVideo;
    private boolean isFavorite = false;
    private Button favoriteBtn, planBtn;
    private Meal currentMeal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_details);

        image = findViewById(R.id.detailsImage);
        name = findViewById(R.id.detailsName);
        area = findViewById(R.id.detailsArea);
        areaFlag = findViewById(R.id.detailsFlag);
        instructions = findViewById(R.id.detailsInstructions);
        ingredientsContainer = findViewById(R.id.ingredientsContainer);
        favoriteBtn = findViewById(R.id.favoriteBtn);
        planBtn = findViewById(R.id.planBtn);

        youtubeWebView = findViewById(R.id.youtubeWebView);
        cardVideo = findViewById(R.id.cardVideo);

        setupWebView();

        presenter = new DetailsPresenter(this);

        String mealId = getIntent().getStringExtra("MEAL_ID");
        presenter.loadMeal(mealId);

    }

    @Override
    public void showMeal(Meal meal) {

        name.setText(meal.getStrMeal());
        area.setText(meal.getStrArea());
        String flag = FlagUtils.getFlag(meal.getStrArea());

        if (flag.isEmpty()) {
            areaFlag.setVisibility(View.GONE);
        } else {
            areaFlag.setText(flag);
        }
        instructions.setText(meal.getStrInstructions());
        ingredientsContainer.removeAllViews();
        currentMeal = meal;
        planBtn.setOnClickListener(v -> openDatePicker());
        String userId = SessionManager.getUserId();

        isFavorite = DatabaseClient.getInstance(this)
                .favoriteDao()
                .isFavorite(meal.getIdMeal(),userId) > 0;

        updateFavoriteButton();

        for (int i = 1; i <= 20; i++) {

            try {
                Field field = meal.getClass().getDeclaredField("ingredient" + i);
                field.setAccessible(true);

                String ingredient = (String) field.get(meal);

                if (ingredient != null && !ingredient.trim().isEmpty()) {

                    TextView tv = new TextView(this);
                    tv.setText("• " + ingredient);
                    ingredientsContainer.addView(tv);
                }

            } catch (Exception ignored) {}
        }

        setupYoutubeVideo(meal.getStrYoutube());

        Log.d("YOUTUBE_URL", meal.getStrYoutube());

        Glide.with(this)
                .load(meal.getStrMealThumb())
                .into(image);

        favoriteBtn.setOnClickListener(v -> {
            FavoriteMeal fav = new FavoriteMeal(
                    currentMeal.getIdMeal(),
                    currentMeal.getStrMeal(),
                    currentMeal.getStrMealThumb(),
                    userId
            );

            if (isFavorite) {

                new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                        .setTitle("Remove Favorite")
                        .setMessage("Do you want to remove this meal from favorites?")
                        .setPositiveButton("Remove", (dialog, which) -> {

                            DatabaseClient.getInstance(this)
                                    .favoriteDao()
                                    .deleteByMealId(fav.idMeal, userId);

                            isFavorite = false;
                            updateFavoriteButton();

                            Toast.makeText(this,
                                    "Removed from favorites",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();

            } else {

                DatabaseClient.getInstance(this)
                        .favoriteDao()
                        .insert(fav);

                isFavorite = true;
                updateFavoriteButton();

                Toast.makeText(this,
                        "Added to favorites",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
private void openDatePicker() {

    Calendar calendar = Calendar.getInstance();

    DatePickerDialog dialog = new DatePickerDialog(
            this,
            (view, year, month, dayOfMonth) -> {

                Calendar selected = Calendar.getInstance();
                selected.set(year, month, dayOfMonth);

                Calendar today = Calendar.getInstance();
                today.set(Calendar.HOUR_OF_DAY, 0);
                today.set(Calendar.MINUTE, 0);
                today.set(Calendar.SECOND, 0);
                today.set(Calendar.MILLISECOND, 0);

                if (selected.before(today)) {
                    Toast.makeText(this,
                            "You can only plan for today or future dates",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                SimpleDateFormat format =
                        new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

                String selectedDate = format.format(selected.getTime());

                savePlanForDate(selectedDate);
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
    );

    dialog.getDatePicker().setMinDate(System.currentTimeMillis());

    dialog.show();
}
    private void savePlanForDate(String date) {

        String userId = SessionManager.getUserId();

        WeeklyPlan plan = new WeeklyPlan(
                userId,
                date,
                currentMeal.getIdMeal(),
                currentMeal.getStrMeal(),
                currentMeal.getStrMealThumb()
        );

        DatabaseClient.getInstance(this)
                .weeklyPlanDao()
                .insert(plan);

        Toast.makeText(this,
                "Planned for " + date,
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
    private void updateFavoriteButton() {
        if (isFavorite) {
            favoriteBtn.setText("Remove from Favorites");
            favoriteBtn.setBackgroundColor(getColor(R.color.brandAccent));
            favoriteBtn.setTextColor(getColor(android.R.color.white));
        } else {
            favoriteBtn.setText("Add to Favorites");
            favoriteBtn.setBackgroundColor(getColor(R.color.brandPrimaryLight));
            favoriteBtn.setTextColor(getColor(R.color.brandPrimary));
        }
    }
    private void setupYoutubeVideo(String youtubeUrl) {
        if (youtubeUrl == null || youtubeUrl.isEmpty()) {
            cardVideo.setVisibility(View.GONE);
            return;
        }

        String videoId = extractVideoId(youtubeUrl);
        if (videoId.isEmpty()) {
            cardVideo.setVisibility(View.GONE);
            return;
        }

        cardVideo.setVisibility(View.VISIBLE);

        String html =
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
                        "<style>" +
                        "html, body { margin: 0; padding: 0; background: black; width: 100%; height: 100%; }" +
                        "iframe { width: 100%; height: 100%; border: 0; }" +
                        "</style>" +
                        "</head>" +
                        "<body>" +
                        "<iframe src='https://www.youtube-nocookie.com/embed/" + videoId +
                        "?playsinline=1&rel=0' " +
                        "allow='accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share' " +
                        "allowfullscreen></iframe>" +
                        "</body>" +
                        "</html>";

        youtubeWebView.loadDataWithBaseURL(
                "https://www.youtube-nocookie.com",
                html,
                "text/html",
                "UTF-8",
                null
        );
    }

    private String extractVideoId(String url) {
        try {
            Uri uri = Uri.parse(url);

            if (uri.getQueryParameter("v") != null) {
                return uri.getQueryParameter("v");
            }

            if (url.contains("youtu.be/")) {
                return uri.getLastPathSegment();
            }
        } catch (Exception e) {
            Log.e(TAG, "Video ID extraction failed", e);
        }
        return "";
    }

    private void openYoutubeExternally() {
        if (currentMeal != null && currentMeal.getStrYoutube() != null) {
            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(currentMeal.getStrYoutube())
            );
            startActivity(intent);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (youtubeWebView != null) {
            youtubeWebView.onPause();
            youtubeWebView.pauseTimers();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (youtubeWebView != null) {
            youtubeWebView.onResume();
            youtubeWebView.resumeTimers();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (youtubeWebView != null) {
            youtubeWebView.destroy();
        }
    }
    private void setupWebView() {
        WebSettings webSettings = youtubeWebView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setAllowContentAccess(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        webSettings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);


        webSettings.setUserAgentString(
                "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 " +
                        "Chrome/120.0.0.0 Mobile Safari/537.36"
        );

        youtubeWebView.setLayerType(View.LAYER_TYPE_HARDWARE, null);
        youtubeWebView.setWebChromeClient(new WebChromeClient());

        youtubeWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(
                    WebView view,
                    WebResourceRequest request,
                    WebResourceError error
            ) {
                super.onReceivedError(view, request, error);
                Log.e(TAG, "WebView error, fallback to YouTube app");
                openYoutubeExternally();
            }
        });
    }
}