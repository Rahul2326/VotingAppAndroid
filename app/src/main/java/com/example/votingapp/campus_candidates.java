package com.example.votingapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

public class campus_candidates extends AppCompatActivity {

    private static final String TAG = "CampusCandidates";
    private CardView presidentCard, vicePresidentCard, secretaryCard, jointSecretaryCard;
    private String userRollNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campus_candidates);

        // Retrieve roll number
        Intent incomingIntent = getIntent();
        userRollNumber = incomingIntent.getStringExtra("ROLL_NUMBER");

        if (userRollNumber == null || userRollNumber.isEmpty()) {
            Toast.makeText(this, "Error: User roll number not found.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        Log.d(TAG, "User roll number: " + userRollNumber);

        ImageButton btnBack = findViewById(R.id.btnBackc);
        btnBack.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        // Initialize CardViews
        presidentCard = findViewById(R.id.President);
        vicePresidentCard = findViewById(R.id.VicePresident);
        secretaryCard = findViewById(R.id.Secretary);
        jointSecretaryCard = findViewById(R.id.JointSecretary);

        // Click listeners
        presidentCard.setOnClickListener(v -> {
            Log.d(TAG, "President card clicked");
            try {
                Intent intent = new Intent(campus_candidates.this, President.class);
                intent.putExtra("ROLL_NUMBER", userRollNumber);
                startActivity(intent);
                Log.d(TAG, "President activity started successfully");
            } catch (Exception e) {
                Log.e(TAG, "Error starting President activity: " + e.getMessage());
                Toast.makeText(this, "Error opening President candidates", Toast.LENGTH_SHORT).show();
            }
        });

        vicePresidentCard.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(campus_candidates.this, VicePresident.class);
                intent.putExtra("ROLL_NUMBER", userRollNumber);
                startActivity(intent);
            } catch (Exception e) {
                Log.e(TAG, "Error starting VicePresident activity: " + e.getMessage());
                Toast.makeText(this, "Error opening Vice President candidates", Toast.LENGTH_SHORT).show();
            }
        });

        secretaryCard.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(campus_candidates.this, Secretory.class); // Corrected typo
                intent.putExtra("ROLL_NUMBER", userRollNumber);
                startActivity(intent);
            } catch (Exception e) {
                Log.e(TAG, "Error starting Secretary activity: " + e.getMessage());
                Toast.makeText(this, "Error opening Secretary candidates", Toast.LENGTH_SHORT).show();
            }
        });

        jointSecretaryCard.setOnClickListener(v -> {
            Toast.makeText(this, "Joint Secretary feature coming soon!", Toast.LENGTH_SHORT).show();
        });
    }
}