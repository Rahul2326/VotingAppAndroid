package com.example.votingapp;



import android.content.Intent;

import android.os.Bundle;

import android.widget.Button;

import android.widget.EditText;

import android.widget.TextView;

import android.widget.Toast;



import androidx.appcompat.app.AppCompatActivity;



public class login extends AppCompatActivity {



    private EditText etRollNumber, etPassword;

    private Button btnLogin;

    private TextView tvSignUp;

    private DataBaseHelper dbHelper;



    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);



// Initialize views and database helper

        etRollNumber = findViewById(R.id.studentID);

        etPassword = findViewById(R.id.password);

        btnLogin = findViewById(R.id.btnlogin);

        tvSignUp = findViewById(R.id.txtsignup);



        dbHelper = new DataBaseHelper(this);



        btnLogin.setOnClickListener(v -> handleLogin());

        tvSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, sign_up.class);
            startActivity(intent);
        });

    }



    private void handleLogin() {

        String rollNumber = etRollNumber.getText().toString().trim();

        String password = etPassword.getText().toString().trim();



        if (rollNumber.isEmpty() || password.isEmpty()) {

            Toast.makeText(this, "Please enter your roll number and password", Toast.LENGTH_SHORT).show();

            return;

        }



// Add a null check to prevent NullPointerException

        if (dbHelper != null) {

// First, check if the user exists in the registered users table

            if (dbHelper.checkUser(rollNumber, password)) {

                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();



// Get the user's name from the database

                String userName = dbHelper.getUserName(rollNumber);



// Navigate to the main app activity (MainActivity.java)

                Intent intent = new Intent(login.this, MainActivity.class);

// Pass both the name and the crucial roll number

                intent.putExtra("USER_NAME", userName);

                intent.putExtra("ROLL_NUMBER", rollNumber);

                startActivity(intent);

                finish();

            } else {

                Toast.makeText(this, "Invalid roll number or password", Toast.LENGTH_SHORT).show();

            }

        } else {

            Toast.makeText(this, "Database error. Please restart the app.", Toast.LENGTH_SHORT).show();

        }

    }

}