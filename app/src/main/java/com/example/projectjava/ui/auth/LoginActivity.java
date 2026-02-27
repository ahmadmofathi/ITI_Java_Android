package com.example.projectjava.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projectjava.R;
import com.example.projectjava.mvp.contract.AuthContract;
import com.example.projectjava.mvp.presenter.AuthPresenter;
import com.example.projectjava.ui.home.HomeActivity;

import com.google.android.gms.auth.api.signin.*;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.*;

import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;

import java.util.Arrays;

public class LoginActivity extends AppCompatActivity implements AuthContract.View {

    private AuthPresenter presenter;
    private EditText email, password;

    private GoogleSignInClient googleSignInClient;
    private CallbackManager callbackManager;

    private static final int RC_SIGN_IN = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.emailInput);
        password = findViewById(R.id.passwordInput);

        presenter = new AuthPresenter(this);
        presenter.checkUser();

        // ===== Email Login =====
        findViewById(R.id.loginBtn).setOnClickListener(v ->
                presenter.login(
                        email.getText().toString().trim(),
                        password.getText().toString().trim()
                )
        );

        findViewById(R.id.registerBtn).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );

        // ================= GOOGLE SIGN IN =================

        GoogleSignInOptions gso =
                new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                        .requestIdToken(getString(R.string.default_web_client_id))
                        .requestEmail()
                        .build();

        googleSignInClient = GoogleSignIn.getClient(this, gso);

        MaterialButton googleBtn = findViewById(R.id.googleSignInBtn);
        googleBtn.setOnClickListener(v -> {

            googleSignInClient.signOut().addOnCompleteListener(this, task -> {

                Intent signInIntent = googleSignInClient.getSignInIntent();
                startActivityForResult(signInIntent, RC_SIGN_IN);

            });

        });

        // ================= FACEBOOK SIGN IN =================

        callbackManager = CallbackManager.Factory.create();

        MaterialButton facebookBtn = findViewById(R.id.facebookSignInBtn);

        facebookBtn.setOnClickListener(v -> {
            LoginManager.getInstance().logInWithReadPermissions(
                    LoginActivity.this,
                    Arrays.asList("email", "public_profile")
            );
        });

        LoginManager.getInstance().registerCallback(
                callbackManager,
                new FacebookCallback<LoginResult>() {
                    @Override
                    public void onSuccess(LoginResult loginResult) {
                        handleFacebookAccessToken(loginResult.getAccessToken());
                    }

                    @Override
                    public void onCancel() {
                        Toast.makeText(LoginActivity.this,
                                "Facebook login cancelled",
                                Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onError(FacebookException error) {
                        Toast.makeText(LoginActivity.this,
                                "Facebook login failed",
                                Toast.LENGTH_SHORT).show();
                    }
                }
        );


        // Guest Mode
//        findViewById(R.id.guestBtn).setOnClickListener(v -> {
//            startActivity(new Intent(this, HomeActivity.class));
//            finish();
//        });
    }

    // ================= ACTIVITY RESULT =================

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Google result
        if (requestCode == RC_SIGN_IN) {

            Task<GoogleSignInAccount> task =
                    GoogleSignIn.getSignedInAccountFromIntent(data);

            try {
                GoogleSignInAccount account =
                        task.getResult(ApiException.class);

                firebaseAuthWithGoogle(account.getIdToken());

            } catch (ApiException e) {
                Toast.makeText(this,
                        "Google sign in failed",
                        Toast.LENGTH_SHORT).show();
            }
        }

        // Facebook result
        callbackManager.onActivityResult(requestCode, resultCode, data);
    }

    // ================= GOOGLE FIREBASE =================

    private void firebaseAuthWithGoogle(String idToken) {

        AuthCredential credential =
                GoogleAuthProvider.getCredential(idToken, null);

        FirebaseAuth.getInstance()
                .signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {
                        goToHome();
                    } else {
                        Toast.makeText(this,
                                "Google authentication failed",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // ================= FACEBOOK FIREBASE =================

    private void handleFacebookAccessToken(AccessToken token) {

        AuthCredential credential =
                FacebookAuthProvider.getCredential(token.getToken());

        FirebaseAuth.getInstance()
                .signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {
                        goToHome();
                    } else {
                        Toast.makeText(this,
                                "Facebook authentication failed",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // ================= NAVIGATION =================

    private void goToHome() {
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }

    @Override
    public void navigateToHome() {
        goToHome();
    }

    @Override
    public void showError(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}