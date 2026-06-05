package com.example.emergencyguide;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.emergencyguide.adapter.FirstAidAdapter;
import com.example.emergencyguide.model.FirstAidModel;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatDelegate;

import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<FirstAidModel> list;
    FirstAidAdapter adapter;

    Button helpBtn, mapBtn, contactBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        helpBtn = findViewById(R.id.helpBtn);

        mapBtn = findViewById(R.id.mapBtn);

        contactBtn = findViewById(R.id.contactBtn);

        // LIST INITIALIZE
        // LIST INITIALIZE
        list = new ArrayList<>();

// ===================== BURNS =====================
        list.add(new FirstAidModel(
                R.drawable.burn,
                "Burns",
                "Symptoms:\n" +
                        "• Red or peeling skin\n" +
                        "• Pain and swelling\n" +
                        "• Blisters\n" +
                        "• Severe burns may appear white or black\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Move patient away from heat or fire source\n" +
                        "2. Cool the burn under clean running water for 20 minutes\n" +
                        "3. Remove rings, watches, or tight clothing carefully\n" +
                        "4. Cover burn with sterile non-stick bandage\n" +
                        "5. Keep patient hydrated\n\n" +

                        "Do NOT:\n" +
                        "• Do not apply ice directly\n" +
                        "• Do not use toothpaste, butter, or oil\n" +
                        "• Do not burst blisters\n\n" +

                        "Emergency:\n" +
                        "• Call emergency services for large or deep burns\n" +
                        "• Seek hospital care immediately for facial or electrical burns"
        ));

// ===================== BLEEDING =====================
        list.add(new FirstAidModel(
                R.drawable.bleeding,
                "Bleeding",
                "Symptoms:\n" +
                        "• Blood flowing from wound\n" +
                        "• Weakness or dizziness\n" +
                        "• Pale skin\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Wear gloves if available\n" +
                        "2. Apply firm pressure using clean cloth or gauze\n" +
                        "3. Raise injured area above heart level if possible\n" +
                        "4. Keep pressure until bleeding stops\n\n" +

                        "Do NOT:\n" +
                        "• Do not remove deeply embedded objects\n" +
                        "• Do not repeatedly remove cloth to check wound\n\n" +

                        "Emergency:\n" +
                        "• Call ambulance if bleeding is severe or uncontrollable"
        ));

// ===================== HEART ATTACK =====================
        list.add(new FirstAidModel(
                R.drawable.heart,
                "Heart Attack",
                "Symptoms:\n" +
                        "• Chest pressure or pain\n" +
                        "• Pain in arm, neck, jaw, or back\n" +
                        "• Sweating and nausea\n" +
                        "• Difficulty breathing\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Call emergency services immediately\n" +
                        "2. Help patient sit comfortably\n" +
                        "3. Loosen tight clothes\n" +
                        "4. Keep patient calm and still\n" +
                        "5. Give aspirin only if doctor advised before\n\n" +

                        "Do NOT:\n" +
                        "• Do not let patient walk unnecessarily\n" +
                        "• Do not ignore chest pain\n\n" +

                        "Emergency:\n" +
                        "• Start CPR if patient becomes unconscious"
        ));

// ===================== CPR =====================
        list.add(new FirstAidModel(
                R.drawable.cpr,
                "CPR Guide",
                "Symptoms:\n" +
                        "• No breathing\n" +
                        "• No pulse\n" +
                        "• Unconsciousness\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Call emergency services immediately\n" +
                        "2. Place patient on flat surface\n" +
                        "3. Push hard and fast in center of chest\n" +
                        "4. Give 100–120 compressions per minute\n" +
                        "5. Continue until medical help arrives\n\n" +

                        "Do NOT:\n" +
                        "• Do not stop CPR too early\n" +
                        "• Do not bend arms during compressions\n\n" +

                        "Emergency:\n" +
                        "• Use AED machine if available"
        ));

// ===================== FRACTURES =====================
        list.add(new FirstAidModel(
                R.drawable.bone,
                "Fractures",
                "Symptoms:\n" +
                        "• Severe pain\n" +
                        "• Swelling or bruising\n" +
                        "• Bone deformity\n" +
                        "• Difficulty moving limb\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Keep injured area completely still\n" +
                        "2. Support with splint or cloth\n" +
                        "3. Apply ice wrapped in cloth\n" +
                        "4. Elevate limb gently if possible\n\n" +

                        "Do NOT:\n" +
                        "• Do not try to straighten bone\n" +
                        "• Do not move patient unnecessarily\n\n" +

                        "Emergency:\n" +
                        "• Take patient to hospital immediately"
        ));

// ===================== SNAKE BITE =====================
        list.add(new FirstAidModel(
                R.drawable.snake,
                "Snake Bite",
                "Symptoms:\n" +
                        "• Fang marks\n" +
                        "• Swelling and pain\n" +
                        "• Nausea or dizziness\n" +
                        "• Difficulty breathing\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Keep patient calm and still\n" +
                        "2. Keep bitten limb below heart level\n" +
                        "3. Remove jewelry or tight clothing\n" +
                        "4. Transport patient to hospital quickly\n\n" +

                        "Do NOT:\n" +
                        "• Do not cut wound\n" +
                        "• Do not suck venom\n" +
                        "• Do not apply ice or tourniquet\n\n" +

                        "Emergency:\n" +
                        "• Seek emergency medical treatment immediately"
        ));

// ===================== ELECTRIC SHOCK =====================
        list.add(new FirstAidModel(
                R.drawable.shock,
                "Electric Shock",
                "Symptoms:\n" +
                        "• Burns\n" +
                        "• Unconsciousness\n" +
                        "• Trouble breathing\n" +
                        "• Muscle spasms\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Turn off electricity source first\n" +
                        "2. Use non-metal object to separate victim if needed\n" +
                        "3. Check breathing and pulse\n" +
                        "4. Start CPR if necessary\n\n" +

                        "Do NOT:\n" +
                        "• Do not touch victim before power is off\n\n" +

                        "Emergency:\n" +
                        "• Call emergency services immediately"
        ));

// ===================== POISONING =====================
        list.add(new FirstAidModel(
                R.drawable.poisoning,
                "Poisoning",
                "Symptoms:\n" +
                        "• Vomiting\n" +
                        "• Confusion\n" +
                        "• Stomach pain\n" +
                        "• Difficulty breathing\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Identify poison if possible\n" +
                        "2. Call poison control or emergency services\n" +
                        "3. Keep patient calm\n" +
                        "4. Give water only if advised by doctor\n\n" +

                        "Do NOT:\n" +
                        "• Do not force vomiting\n" +
                        "• Do not give random medicines\n\n" +

                        "Emergency:\n" +
                        "• Take poison container to hospital if possible"
        ));

// ===================== ANIMAL BITE =====================
        list.add(new FirstAidModel(
                R.drawable.animal,
                "Animal Bite",
                "Symptoms:\n" +
                        "• Bite marks\n" +
                        "• Bleeding and pain\n" +
                        "• Swelling\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Wash wound with soap and water for 10 minutes\n" +
                        "2. Apply antiseptic solution\n" +
                        "3. Cover with clean bandage\n\n" +

                        "Do NOT:\n" +
                        "• Do not ignore risk of rabies\n\n" +

                        "Emergency:\n" +
                        "• Visit doctor for rabies and tetanus vaccination"
        ));

// ===================== HEAT STROKE =====================
        list.add(new FirstAidModel(
                R.drawable.heat,
                "Heat Stroke",
                "Symptoms:\n" +
                        "• High body temperature\n" +
                        "• Dizziness\n" +
                        "• Rapid heartbeat\n" +
                        "• Confusion or fainting\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Move patient to cool shaded area\n" +
                        "2. Remove extra clothing\n" +
                        "3. Apply cool wet cloths\n" +
                        "4. Give cool water slowly if conscious\n\n" +

                        "Do NOT:\n" +
                        "• Do not give ice-cold drinks quickly\n\n" +

                        "Emergency:\n" +
                        "• Seek emergency help if patient faints"
        ));

// ===================== FEVER =====================
        list.add(new FirstAidModel(
                R.drawable.fever,
                "Fever",
                "Symptoms:\n" +
                        "• High body temperature\n" +
                        "• Sweating\n" +
                        "• Weakness and chills\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Encourage rest\n" +
                        "2. Give plenty of fluids\n" +
                        "3. Use prescribed fever medicine\n" +
                        "4. Monitor temperature regularly\n\n" +

                        "Do NOT:\n" +
                        "• Do not overdress patient\n" +
                        "• Do not ignore persistent high fever\n\n" +

                        "Emergency:\n" +
                        "• Visit doctor if fever lasts more than 3 days"
        ));

// ===================== NOSE BLEED =====================
        list.add(new FirstAidModel(
                R.drawable.nose,
                "Nose Bleeding",
                "Symptoms:\n" +
                        "• Blood from nose\n" +
                        "• Dizziness in severe cases\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Sit patient upright\n" +
                        "2. Lean slightly forward\n" +
                        "3. Pinch soft part of nose for 10 minutes\n" +
                        "4. Apply cold compress gently\n\n" +

                        "Do NOT:\n" +
                        "• Do not tilt head backward\n" +
                        "• Do not blow nose immediately\n\n" +

                        "Emergency:\n" +
                        "• Seek medical care if bleeding continues over 20 minutes"
        ));

// ===================== ASTHMA =====================
        list.add(new FirstAidModel(
                R.drawable.asthama,
                "Asthma Attack",
                "Symptoms:\n" +
                        "• Wheezing\n" +
                        "• Difficulty breathing\n" +
                        "• Chest tightness\n" +
                        "• Fast breathing\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Help patient sit upright\n" +
                        "2. Assist with prescribed inhaler\n" +
                        "3. Keep patient calm\n" +
                        "4. Encourage slow deep breaths\n\n" +

                        "Do NOT:\n" +
                        "• Do not make patient lie flat\n" +
                        "• Do not leave patient alone\n\n" +

                        "Emergency:\n" +
                        "• Call ambulance if breathing worsens"
        ));

// ===================== ROAD ACCIDENT =====================
        list.add(new FirstAidModel(
                R.drawable.accident,
                "Road Accident",
                "Symptoms:\n" +
                        "• Bleeding\n" +
                        "• Broken bones\n" +
                        "• Unconsciousness\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Ensure area is safe\n" +
                        "2. Call ambulance immediately\n" +
                        "3. Check breathing and pulse\n" +
                        "4. Control bleeding carefully\n\n" +

                        "Do NOT:\n" +
                        "• Do not move injured person unless danger exists\n\n" +

                        "Emergency:\n" +
                        "• Contact Rescue 1122 immediately"
        ));

// ===================== FIRE EMERGENCY =====================
        list.add(new FirstAidModel(
                R.drawable.fire,
                "Fire Emergency",
                "Symptoms:\n" +
                        "• Fire and heavy smoke\n" +
                        "• Burns\n" +
                        "• Breathing difficulty\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Evacuate building immediately\n" +
                        "2. Stay low under smoke\n" +
                        "3. Use extinguisher only if safe\n\n" +

                        "Do NOT:\n" +
                        "• Do not use elevators\n" +
                        "• Do not return inside burning building\n\n" +

                        "Emergency:\n" +
                        "• Call Fire Brigade immediately"
        ));

// ===================== GAS LEAK =====================
        list.add(new FirstAidModel(
                R.drawable.gas,
                "Gas Leak",
                "Symptoms:\n" +
                        "• Strong gas smell\n" +
                        "• Headache\n" +
                        "• Dizziness\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Open all doors and windows\n" +
                        "2. Turn off gas supply\n" +
                        "3. Leave area immediately\n\n" +

                        "Do NOT:\n" +
                        "• Do not use electrical switches\n" +
                        "• Do not light matches or fire\n\n" +

                        "Emergency:\n" +
                        "• Call gas emergency services"
        ));

// ===================== EARTHQUAKE =====================
        list.add(new FirstAidModel(
                R.drawable.earthquake,
                "Earthquake",
                "Symptoms:\n" +
                        "• Ground shaking\n" +
                        "• Falling objects\n\n" +

                        "Immediate First Aid:\n" +
                        "1. Drop to ground\n" +
                        "2. Take cover under sturdy table\n" +
                        "3. Hold on until shaking stops\n" +
                        "4. Move to open area afterward\n\n" +

                        "Do NOT:\n" +
                        "• Do not use elevators\n" +
                        "• Do not stand near windows\n\n" +

                        "Emergency:\n" +
                        "• Follow official evacuation instructions"
        ));

        list.add(new FirstAidModel(
                R.drawable.firstaidkit,
                "First Aid Kit Guide",
                "Essential Items:\n\n" +

                        "• Bandages\n" +
                        "• Antiseptic\n" +
                        "• Cotton\n" +
                        "• Gloves\n" +
                        "• Scissors\n" +
                        "• Pain Reliever\n" +
                        "• Thermometer\n\n" +

                        "Keep your first aid kit updated and accessible."
        ));




        // ADAPTER
        adapter = new FirstAidAdapter(this, list);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);

        // HELPLINE BUTTON
        helpBtn.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this,
                    HelplineActivity.class);

            startActivity(intent);

        });

        // MAP BUTTON
        mapBtn.setOnClickListener(v -> {

            Uri gmmIntentUri = Uri.parse("geo:0,0?q=nearby+hospitals");

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);

            mapIntent.setPackage("com.google.android.apps.maps");

            startActivity(mapIntent);

        });
        contactBtn.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("vnd.android.cursor.dir/contact");

            startActivity(intent);

        });
        Button aiBtn = findViewById(R.id.aiBtn);

        aiBtn.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AIActivity.class);

            startActivity(intent);

        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_main, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.about) {

            startActivity(new Intent(
                    MainActivity.this,
                    AboutActivity.class));

            return true;
        }

        if (id == R.id.privacy) {

            startActivity(new Intent(
                    MainActivity.this,
                    PrivacyPolicyActivity.class));

            return true;
        }

        if (id == R.id.share) {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                            "Be Prepared, Save Lives!\n\n"
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share App"));

            return true;
        }

        if (id == R.id.logout) {

            FirebaseAuth.getInstance().signOut();

            Intent intent = new Intent(
                    MainActivity.this,
                    LoginActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);

            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}