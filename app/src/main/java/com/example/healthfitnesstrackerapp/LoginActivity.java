package com.example.healthfitnesstrackerapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.healthfitnesstrackerapp.database.DatabaseHelper;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize Database
        databaseHelper = new DatabaseHelper(this);

        // Initialize Views
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvRegister = findViewById(R.id.tvRegister);

        // Load saved email and password
        SharedPreferences preferences = getSharedPreferences("LoginData", MODE_PRIVATE);

        String savedEmail = preferences.getString("email", "");
        String savedPassword = preferences.getString("password", "");

        etEmail.setText(savedEmail);
        etPassword.setText(savedPassword);

        // Login Button
        btnLogin.setOnClickListener(v -> loginUser());

        // Register Button
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter Email and Password", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = databaseHelper.checkLogin(email, password);

        if (success) {

            // Save email & password for next time
            SharedPreferences preferences = getSharedPreferences("LoginData", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();

            editor.putString("email", email);
            editor.putString("password", password);

            editor.apply();

            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();

        } else {

            Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();

        }
    }
}