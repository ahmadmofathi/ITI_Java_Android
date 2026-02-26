package com.example.projectjava.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.projectjava.R;
import com.example.projectjava.mvp.contract.AuthContract;
import com.example.projectjava.mvp.presenter.AuthPresenter;
import com.example.projectjava.ui.home.HomeActivity;

public class LoginActivity extends AppCompatActivity implements AuthContract.View {

    private AuthPresenter presenter;
    private EditText email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.emailInput);
        password = findViewById(R.id.passwordInput);

        presenter = new AuthPresenter(this);

        presenter.checkUser();

        findViewById(R.id.loginBtn).setOnClickListener(v ->
                presenter.login(
                        email.getText().toString(),
                        password.getText().toString()
                )
        );

        findViewById(R.id.registerBtn).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );
    }

    @Override
    public void navigateToHome() {
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }

    @Override
    public void showError(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}