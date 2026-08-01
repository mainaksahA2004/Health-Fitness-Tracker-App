package com.example.healthfitnesstrackerapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Steps
        View cardSteps = findViewById(R.id.cardSteps);
        cardSteps.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, StepsActivity.class)));

        // Water
        View cardWater = findViewById(R.id.cardWater);
        cardWater.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, WaterActivity.class)));

        // Workout Button
        View btnWorkout = findViewById(R.id.btnStartWorkout);
        btnWorkout.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, WorkoutActivity.class)));

        // Meal Plan
        View mealPlan = findViewById(R.id.cardMealPlan);
        mealPlan.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, MealActivity.class)));

        // Calories Card
        View calories = findViewById(R.id.cardCalories);
        calories.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProgressActivity.class)));

        // Heart Card
        View heart = findViewById(R.id.cardHeart);
        heart.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProgressActivity.class)));
    }
}