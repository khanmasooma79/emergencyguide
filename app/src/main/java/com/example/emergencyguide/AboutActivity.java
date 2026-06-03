package com.example.emergencyguide;
import android.widget.TextView;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        TextView aboutText = findViewById(R.id.aboutText);

        aboutText.setText(
                "Emergency Guide App\n\n" +

                        "Version 1.0\n\n" +

                        "Developed By:\n" +
                        "AbdulWahab Khan\n" +
                        "Masooma Khan\n\n" +

                        "Features:\n" +
                        "• First Aid Guides\n" +
                        "• Emergency Helpline Numbers\n" +
                        "• Nearby Hospitals\n" +
                        "• Phone Contacts Access\n" +
                        "• Emergency Contact Calling\n" +
                        "• Hospital Location Finder\n\n" +

                        "Description:\n" +
                        "This app helps users handle emergency situations.\n\n" +
                        "It provides first aid guidance and quick access to emergency services.\n\n" +

                        "\"Be Prepared, Save Lives!\""
        );
    }
}