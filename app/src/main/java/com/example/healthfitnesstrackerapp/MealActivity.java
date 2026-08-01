package com.example.healthfitnesstrackerapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MealActivity extends AppCompatActivity {

    String[] meals = {
            "🥣 Breakfast - Oats & Milk",
            "🍌 Morning Snack - Banana",
            "🍗 Lunch - Grilled Chicken & Rice",
            "🍎 Evening Snack - Apple",
            "🥗 Dinner - Salad & Soup",
            "🥚 Boiled Eggs",
            "🥜 Mixed Nuts",
            "🥛 Protein Shake",
            "🐟 Fish & Vegetables",
            "🍉 Watermelon"
    };

    String[] mealInfo = {
            "Calories: 250 kcal\nRich in Fiber & Protein",
            "Calories: 100 kcal\nRich in Potassium",
            "Calories: 550 kcal\nHigh Protein Meal",
            "Calories: 95 kcal\nRich in Vitamins",
            "Calories: 300 kcal\nLow Fat Dinner",
            "Calories: 150 kcal\nHigh Protein",
            "Calories: 180 kcal\nHealthy Fats",
            "Calories: 220 kcal\nProtein Supplement",
            "Calories: 400 kcal\nOmega-3 & Protein",
            "Calories: 80 kcal\nHydrating Fruit"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal);

        ListView mealList = findViewById(R.id.mealList);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                meals
        );

        mealList.setAdapter(adapter);

        mealList.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(
                        MealActivity.this,
                        mealInfo[position],
                        Toast.LENGTH_LONG
                ).show()
        );
    }
}