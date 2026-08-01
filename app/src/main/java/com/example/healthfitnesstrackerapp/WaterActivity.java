package com.example.healthfitnesstrackerapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WaterActivity extends AppCompatActivity {

    private TextView txtWaterCount;

    private int waterCount = 0;

    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "WaterTracker";
    private static final String KEY_WATER = "water_count";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water);

        txtWaterCount = findViewById(R.id.txtWaterCount);
        Button btnAddWater = findViewById(R.id.btnAddWater);
        Button btnRemoveWater = findViewById(R.id.btnRemoveWater);
        Button btnReset = findViewById(R.id.btnResetWater);

        sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);

        waterCount = sharedPreferences.getInt(KEY_WATER, 0);
        updateWaterCount();

        btnAddWater.setOnClickListener(v -> {
            waterCount++;
            updateWaterCount();
            saveWaterCount();
        });

        btnRemoveWater.setOnClickListener(v -> {
            if (waterCount > 0) {
                waterCount--;
                updateWaterCount();
                saveWaterCount();
            } else {
                Toast.makeText(this, "Water count cannot be less than 0", Toast.LENGTH_SHORT).show();
            }
        });

        btnReset.setOnClickListener(v -> {
            waterCount = 0;
            updateWaterCount();
            saveWaterCount();
            Toast.makeText(this, "Water intake reset", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateWaterCount() {
        txtWaterCount.setText("Water Intake: " + waterCount + " Glass(es)");
    }

    private void saveWaterCount() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(KEY_WATER, waterCount);
        editor.apply();
    }
}