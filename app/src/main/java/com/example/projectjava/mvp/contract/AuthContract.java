package com.example.projectjava.mvp.contract;

public interface AuthContract {

    interface View {
        void navigateToHome();
        void showError(String msg);
    }

    interface Presenter {
        void login(String email, String password);
        void register(String email, String password);
        void checkUser();
    }
}
