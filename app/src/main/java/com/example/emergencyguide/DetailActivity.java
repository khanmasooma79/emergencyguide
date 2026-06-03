package com.example.emergencyguide;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    TextView title, detail;
    ImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        title = findViewById(R.id.title);
        detail = findViewById(R.id.detail);
        image = findViewById(R.id.detailImage);

        title.setText(getIntent().getStringExtra("title"));

        detail.setText(getIntent().getStringExtra("detail"));

        image.setImageResource(
                getIntent().getIntExtra("image",0)
        );
    }
}