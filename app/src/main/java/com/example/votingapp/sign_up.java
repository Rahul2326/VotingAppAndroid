package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class sign_up extends AppCompatActivity {

    private EditText etName, etRollNumber, etPassword;
    private Button btnSignUp;
    private TextView tvLogin;
    private DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // Initialize views and database helper
        etName = findViewById(R.id.etName);
        etRollNumber = findViewById(R.id.etRollNumber);
        etPassword = findViewById(R.id.etPassword);
        btnSignUp = findViewById(R.id.btnSignUp);
        tvLogin = findViewById(R.id.tvLogin);
        dbHelper = new DataBaseHelper(this);

        btnSignUp.setOnClickListener(v -> handleSignUp());
        tvLogin.setOnClickListener(v -> {
            // Redirect to the LoginActivity
            startActivity(new Intent(sign_up.this, login.class));
            finish();
        });
    }

    private void handleSignUp() {
        String name = etName.getText().toString().trim();
        String rollNumber = etRollNumber.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (name.isEmpty() || rollNumber.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Step 1: Check if the roll number is authorized
        if (dbHelper.isRollNumberAuthorized(rollNumber)) {
            // Step 2: Check if the user is already registered
            if (dbHelper.checkUser(rollNumber, password)) {
                Toast.makeText(this, "You are already registered! Please log in.", Toast.LENGTH_LONG).show();
            } else {
                // Step 3: Register the new user with name
                boolean isRegistered = dbHelper.registerUser(rollNumber, name, password);
                if (isRegistered) {
                    Toast.makeText(this, "Sign up successful! Please log in.", Toast.LENGTH_LONG).show();
                    // Optional: Redirect to login page after successful sign up
                    startActivity(new Intent(sign_up.this, login.class));
                    finish();
                } else {
                    Toast.makeText(this, "Sign up failed. Please try again.", Toast.LENGTH_SHORT).show();
                }
            }
        } else {
            // Roll number is not in the authorized list
            Toast.makeText(this, "Unauthorized roll number.", Toast.LENGTH_SHORT).show();
        }
    }
}

