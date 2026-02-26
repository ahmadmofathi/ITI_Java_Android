package com.example.projectjava.ui.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.projectjava.R;
import com.example.projectjava.ui.auth.LoginActivity;
import com.example.projectjava.ui.home.HomeActivity;
import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {

            if (FirebaseAuth.getInstance().getCurrentUser() != null) {

                // User already logged in
                startActivity(new Intent(this, HomeActivity.class));

            } else {

                // User not logged in
                startActivity(new Intent(this, LoginActivity.class));
            }

            finish();

        }, 5000);
    }
}