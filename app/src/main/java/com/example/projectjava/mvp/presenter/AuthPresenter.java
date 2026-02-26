package com.example.projectjava.mvp.presenter;

import com.example.projectjava.mvp.contract.AuthContract;
import com.google.firebase.auth.FirebaseAuth;

public class AuthPresenter implements AuthContract.Presenter {

    private AuthContract.View view;
    private FirebaseAuth auth;

    public AuthPresenter(AuthContract.View view) {
        this.view = view;
        auth = FirebaseAuth.getInstance();
    }

    @Override
    public void login(String email, String password) {

        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    view.navigateToHome();
                })
                .addOnFailureListener(e -> {
                    view.showError(e.getMessage());
                });
    }

    @Override
    public void register(String email, String password) {

        auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    view.navigateToHome();
                })
                .addOnFailureListener(e -> {
                    view.showError(e.getMessage());
                });
    }

    @Override
    public void checkUser() {
        if (auth.getCurrentUser() != null) {
            view.navigateToHome();
        }
    }
}