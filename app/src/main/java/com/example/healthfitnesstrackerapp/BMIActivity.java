package com.example.healthfitnesstrackerapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BMIActivity extends AppCompatActivity {

    EditText etWeight, etHeight;
    Button btnCalculate;
    TextView txtBMI, txtCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);

        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);

        btnCalculate = findViewById(R.id.btnCalculate);

        txtBMI = findViewById(R.id.txtBMI);
        txtCategory = findViewById(R.id.txtCategory);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String weightStr = etWeight.getText().toString().trim();
                String heightStr = etHeight.getText().toString().trim();

                if (weightStr.isEmpty() || heightStr.isEmpty()) {
                    Toast.makeText(BMIActivity.this,
                            "Please enter weight and height",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                double weight = Double.parseDouble(weightStr);
                double heightCm = Double.parseDouble(heightStr);

                double heightMeter = heightCm / 100.0;

                double bmi = weight / (heightMeter * heightMeter);

                txtBMI.setText(String.format("BMI : %.2f", bmi));

                String category;

                if (bmi < 18.5) {
                    category = "Underweight";
                } else if (bmi < 25) {
                    category = "Normal Weight";
                } else if (bmi < 30) {
                    category = "Overweight";
                } else {
                    category = "Obese";
                }

                txtCategory.setText("Category : " + category);
            }
        });
    }
}