package com.example.emergencyguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HelplineActivity extends AppCompatActivity {

    Button btn1122, btnEdhi, btnChhipa, btnFire, btnHealth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_helpline);

        btn1122 = findViewById(R.id.btn1122);
        btnEdhi = findViewById(R.id.btnEdhi);
        btnChhipa = findViewById(R.id.btnChhipa);
        btnFire = findViewById(R.id.btnFire);
        btnHealth = findViewById(R.id.btnHealth);

        btn1122.setOnClickListener(v ->
                startActivity(new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:1122")
                )));

        btnEdhi.setOnClickListener(v ->
                startActivity(new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:115")
                )));

        btnChhipa.setOnClickListener(v ->
                startActivity(new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:1020")
                )));

        btnFire.setOnClickListener(v ->
                startActivity(new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:16")
                )));

        btnHealth.setOnClickListener(v ->
                startActivity(new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:1166")
                )));
    }
}