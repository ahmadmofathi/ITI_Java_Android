package com.example.projectjava.utils;

import com.google.firebase.auth.FirebaseAuth;

public class SessionManager {

    private static final String GUEST_ID = "guest_local";

    public static String getUserId() {

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            return FirebaseAuth.getInstance().getCurrentUser().getUid();
        }

        return GUEST_ID;
    }
}
