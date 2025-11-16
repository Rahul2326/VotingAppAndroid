package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RelativeLayout mainLayout;
    private String userRollNumber, userName;
    private TextView tvWelcomeName;

    private static final int BALLOT_REQUEST_CODE = 1001; // request code

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWelcomeName = findViewById(R.id.tvWelcomeName);

        // Get initial data
        userName = getIntent().getStringExtra("USER_NAME");
        userRollNumber = getIntent().getStringExtra("ROLL_NUMBER");

        if (userName != null && !userName.isEmpty()) {
            tvWelcomeName.setText("Welcome, " + userName + "!");
        }

        mainLayout = findViewById(R.id.main);
        if (mainLayout != null) {
            Toast.makeText(this, "Main layout loaded successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error: 'main' layout not found!", Toast.LENGTH_SHORT).show();
        }

        // Department candidates
        Button viewBtn = findViewById(R.id.departementbtn);
        viewBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, department_candidates.class);
            intent.putExtra("ROLL_NUMBER", userRollNumber);
            startActivity(intent);
        });

        // Campus candidates
        Button campusBtn = findViewById(R.id.campusBtn);
        campusBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, campus_candidates.class);
            intent.putExtra("ROLL_NUMBER", userRollNumber);
            startActivity(intent);
        });

        // My Ballot
        Button ballotBtn = findViewById(R.id.ballotBtn);
        ballotBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, myBallot.class);
            intent.putExtra("ROLL_NUMBER", userRollNumber);
            intent.putExtra("USER_NAME", userName);
            startActivityForResult(intent, BALLOT_REQUEST_CODE); // ✅ expecting result
        });
    }

    // ✅ Handle result from myBallot
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == BALLOT_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            userRollNumber = data.getStringExtra("ROLL_NUMBER");
            userName = data.getStringExtra("USER_NAME");

            if (userName != null && !userName.isEmpty()) {
                tvWelcomeName.setText("Welcome, " + userName + "!");
            }

            Toast.makeText(this, "Ballot confirmed!", Toast.LENGTH_SHORT).show();
        }
    }
}
