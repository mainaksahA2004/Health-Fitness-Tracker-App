package com.example.healthfitnesstrackerapp;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity {

    TextView txtWater, txtSteps, txtBMI, txtWorkout;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        txtWater = findViewById(R.id.txtWaterProgress);
        txtSteps = findViewById(R.id.txtStepsProgress);
        txtBMI = findViewById(R.id.txtBMIProgress);
        txtWorkout = findViewById(R.id.txtWorkoutProgress);

        // Water Intake
        SharedPreferences waterPref =
                getSharedPreferences("WaterTracker", MODE_PRIVATE);
        int water = waterPref.getInt("water_count", 0);

        // Steps
        SharedPreferences stepPref =
                getSharedPreferences("StepTracker", MODE_PRIVATE);
        int steps = stepPref.getInt("steps", 0);

        // BMI
        SharedPreferences bmiPref =
                getSharedPreferences("BMIData", MODE_PRIVATE);
        String bmi = bmiPref.getString("bmi", "Not Calculated");

        // Workout
        SharedPreferences workoutPref =
                getSharedPreferences("WorkoutTracker", MODE_PRIVATE);
        String workout =
                workoutPref.getString("workout", "Not Completed");

        txtWater.setText(water + " Glasses");
        txtSteps.setText(steps + " Steps");
        txtBMI.setText(bmi);
        txtWorkout.setText(workout);
    }
}