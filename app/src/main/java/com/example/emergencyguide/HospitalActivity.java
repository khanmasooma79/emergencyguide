package com.example.emergencyguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class HospitalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=hospitals near me")
        );

        startActivity(intent);

        finish();
    }
}