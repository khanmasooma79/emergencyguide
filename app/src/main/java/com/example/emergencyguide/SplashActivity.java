package com.example.emergencyguide;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        new android.os.Handler().postDelayed(() -> {

            FirebaseUser user =
                    FirebaseAuth.getInstance().getCurrentUser();

            if (user != null) {

                startActivity(new Intent(
                        SplashActivity.this,
                        MainActivity.class));

            } else {

                startActivity(new Intent(
                        SplashActivity.this,
                        WelcomeActivity.class));
            }

            finish();

        }, 3000);
    }}