package com.example.healthfitnesstrackerapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StepsActivity extends AppCompatActivity {

    TextView tvSteps;

    Button btnAddSteps;
    Button btnResetSteps;
    Button btnBack;

    SharedPreferences preferences;

    int steps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_steps);

        tvSteps = findViewById(R.id.tvSteps);

        btnAddSteps = findViewById(R.id.btnAddSteps);
        btnResetSteps = findViewById(R.id.btnResetSteps);
        btnBack = findViewById(R.id.btnBack);

        preferences = getSharedPreferences("FitnessData", MODE_PRIVATE);

        steps = preferences.getInt("steps", 0);

        tvSteps.setText(String.valueOf(steps));

        btnAddSteps.setOnClickListener(v -> {

            steps += 100;

            tvSteps.setText(String.valueOf(steps));

            SharedPreferences.Editor editor = preferences.edit();
            editor.putInt("steps", steps);
            editor.apply();

        });

        btnResetSteps.setOnClickListener(v -> {

            steps = 0;

            tvSteps.setText("0");

            SharedPreferences.Editor editor = preferences.edit();
            editor.putInt("steps", 0);
            editor.apply();

        });

        btnBack.setOnClickListener(v -> {

            startActivity(new Intent(StepsActivity.this, HomeActivity.class));
            finish();

        });

    }
}