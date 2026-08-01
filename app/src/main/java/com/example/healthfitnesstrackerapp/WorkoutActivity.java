package com.example.healthfitnesstrackerapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WorkoutActivity extends AppCompatActivity {

    ListView workoutList;

    String[] workouts = {
            "🏃 Walking - 30 Minutes",
            "🏃 Running - 20 Minutes",
            "🚴 Cycling - 30 Minutes",
            "🏋 Push Ups - 3 Sets x 15",
            "💪 Squats - 3 Sets x 20",
            "🧘 Yoga - 30 Minutes",
            "🤸 Stretching - 15 Minutes",
            "🔥 Plank - 60 Seconds",
            "🦵 Lunges - 3 Sets x 15",
            "🏃 Jump Rope - 10 Minutes"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        workoutList = findViewById(R.id.workoutList);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                workouts
        );

        workoutList.setAdapter(adapter);

        workoutList.setOnItemClickListener((parent, view, position, id) ->

                Toast.makeText(
                        WorkoutActivity.this,
                        "Selected:\n" + workouts[position],
                        Toast.LENGTH_SHORT
                ).show()

        );
    }
}