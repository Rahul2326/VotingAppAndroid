package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class vote_confirmation extends AppCompatActivity {

    private static final long CARD_DISPLAY_DURATION = 3000; // 3 seconds
    private static final String TAG = "VoteConfirmation";
    private CardView voteConfirmationCard;
    private TextView candidateNameTextView, partyNameTextView;
    private ImageView candidateLogoImageView;
    private Button goHomeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vote_confirmation);

        // Initialize views
        voteConfirmationCard = findViewById(R.id.cardView);
        candidateNameTextView = findViewById(R.id.candidateName);
        partyNameTextView = findViewById(R.id.partyName);
        candidateLogoImageView = findViewById(R.id.candidateLogo);
        goHomeButton = findViewById(R.id.goHomeButton);

        // Handle extras
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String candidateName = extras.getString("CANDIDATE_NAME");
            String partyName = extras.getString("PARTY_NAME");
            int candidateLogoResId = extras.getInt("CANDIDATE_LOGO_RES_ID");
            String rollNumber = extras.getString("ROLL_NUMBER");

            Log.d(TAG, "Received: name=" + candidateName + ", party=" + partyName + ", logoResId=" + candidateLogoResId + ", rollNumber=" + rollNumber);

            if (candidateName != null) {
                candidateNameTextView.setText(candidateName);
            }
            if (partyName != null) {
                partyNameTextView.setText(partyName);
            }
            if (candidateLogoResId != 0) {
                candidateLogoImageView.setImageResource(candidateLogoResId);
            }
        } else {
            Log.w(TAG, "No extras received");
            Toast.makeText(this, "Error: Vote details not found", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Show confirmation
        Toast.makeText(this, "Vote submitted successfully!", Toast.LENGTH_SHORT).show();

        // Hide CardView after 3 seconds
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            voteConfirmationCard.setVisibility(View.GONE);
            Log.d(TAG, "CardView hidden after 3 seconds");
        }, CARD_DISPLAY_DURATION);

        // Handle Go Home button
        goHomeButton.setOnClickListener(v -> navigateToCampusCandidates());

        // Handle back navigation
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                navigateToCampusCandidates();
            }
        });
    }

    private void navigateToCampusCandidates() {
        try {
            Intent intent = new Intent(this, campus_candidates.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("ROLL_NUMBER", getIntent().getStringExtra("ROLL_NUMBER"));
            startActivity(intent);
            finish();
            Log.d(TAG, "Navigated to campus_candidates");
        } catch (Exception e) {
            Log.e(TAG, "Error navigating to campus_candidates: " + e.getMessage());
            Toast.makeText(this, "Error navigating back", Toast.LENGTH_LONG).show();
        }
    }
}