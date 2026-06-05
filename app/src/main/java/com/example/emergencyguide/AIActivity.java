package com.example.emergencyguide;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Callback;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AIActivity extends AppCompatActivity {

    EditText questionEt;
    Button askBtn;
    TextView answerTv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai);

        questionEt = findViewById(R.id.questionEt);
        askBtn = findViewById(R.id.askBtn);
        answerTv = findViewById(R.id.answerTv);
        askBtn.setOnClickListener(v -> {
            String text = questionEt.getText().toString().trim();
            askAI(text);
        });
        askBtn.setOnClickListener(v -> {

            String text = questionEt.getText().toString().toLowerCase();

            if (text.contains("burn")) {

                answerTv.setText(
                        "Possible Emergency: Burn\n\n" +
                                "First Aid:\n" +
                                "• Cool the burn with running water for 20 minutes\n" +
                                "• Cover with a clean cloth\n" +
                                "• Do not apply ice or toothpaste");

            } else if (text.contains("bleeding")) {

                answerTv.setText(
                        "Possible Emergency: Bleeding\n\n" +
                                "First Aid:\n" +
                                "• Apply firm pressure on wound\n" +
                                "• Elevate injured area\n" +
                                "• Seek medical help if bleeding is severe");

            } else if (text.contains("heart")) {

                answerTv.setText(
                        "Possible Emergency: Heart Attack\n\n" +
                                "First Aid:\n" +
                                "• Call ambulance immediately\n" +
                                "• Keep patient calm\n" +
                                "• Loosen tight clothes");

            } else if (text.contains("snake")) {

                answerTv.setText(
                        "Possible Emergency: Snake Bite\n\n" +
                                "First Aid:\n" +
                                "• Keep patient calm\n" +
                                "• Keep bitten area below heart level\n" +
                                "• Go to hospital immediately");

            } else if (text.contains("asthma")) {

                answerTv.setText(
                        "Possible Emergency: Asthma Attack\n\n" +
                                "First Aid:\n" +
                                "• Help patient use inhaler\n" +
                                "• Keep patient sitting upright\n" +
                                "• Call ambulance if condition worsens");

            } else {

                answerTv.setText(
                        "Sorry, I could not identify the emergency.\n\n" +
                                "Try words like:\n" +
                                "Burn\n" +
                                "Bleeding\n" +
                                "Heart Attack\n" +
                                "Snake Bite\n" +
                                "Asthma");
            }
        });
    }
    private void askAI(String userText) {

        OkHttpClient client = new OkHttpClient();

        String apiKey = "PASTE_YOUR_API_KEY_HERE";

        String json = "{\n" +
                "  \"contents\": [{\n" +
                "    \"parts\": [{\"text\": \"You are a medical emergency assistant. Give short first aid advice for: " + userText + "\"}]\n" +
                "  }]\n" +
                "}";

        RequestBody body = RequestBody.create(
                json,
                MediaType.get("application/json")
        );

        Request request = new Request.Builder()
                .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + apiKey)
                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() ->
                        answerTv.setText("Error: " + e.getMessage())
                );
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                ResponseBody responseBody = response.body();
                if (responseBody == null) return;

                String res = responseBody.string();

                try {
                    JSONObject jsonObject = new JSONObject(res);
                    String aiText = jsonObject
                            .getJSONArray("candidates")
                            .getJSONObject(0)
                            .getJSONObject("content")
                            .getJSONArray("parts")
                            .getJSONObject(0)
                            .getString("text");

                    runOnUiThread(() ->
                            answerTv.setText(aiText)
                    );

                } catch (Exception e) {
                    runOnUiThread(() ->
                            answerTv.setText("Parsing error")
                    );
                }
            }
        });
    }
}
