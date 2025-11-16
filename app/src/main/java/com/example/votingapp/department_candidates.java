package com.example.votingapp;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class department_candidates extends AppCompatActivity {

    private Button voteButton1, voteButton2, voteButton3, voteButton4, voteButton5;
    private TextView txtVotesRemaining;
    private final int MAX_VOTES = 3;
    private DataBaseHelper dbHelper;
    private String rollNumber;
    private int votesCast = 0; // will now load from DB

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_department_candidates);

        dbHelper = new DataBaseHelper(this);

        rollNumber = getIntent().getStringExtra("ROLL_NUMBER");
        if (rollNumber == null || rollNumber.isEmpty()) {
            rollNumber = "default_roll";
        }

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        txtVotesRemaining = findViewById(R.id.votesLeftText);

        // Candidate buttons
        voteButton1 = findViewById(R.id.voteButton1);
        voteButton2 = findViewById(R.id.voteButton2);
        voteButton3 = findViewById(R.id.voteButton3);
        voteButton4 = findViewById(R.id.voteButton4);

        // Restore DB state
        loadVotesFromDB();

        // Set click listeners
        voteButton1.setOnClickListener(v -> castVote("Parmpreet Kaur", "DR-1", R.drawable.ic_parampreet, voteButton1));
        voteButton2.setOnClickListener(v -> castVote("Nancy Kukkar", "DR-2", R.drawable.ic_nancy, voteButton2));
        voteButton3.setOnClickListener(v -> castVote("Harkirat Kaur", "DR-3", R.drawable.ic_harkirat, voteButton3));
        voteButton4.setOnClickListener(v -> castVote("Jaskaran Singh", "DR-4", R.drawable.ic_jaskarn, voteButton4));
        if (voteButton5 != null) {
            voteButton5.setOnClickListener(v -> castVote("Another Candidate", "DR-5", R.drawable.ic_person, voteButton5));
        }
    }

    private void castVote(String candidateName, String candidateId, int candidateImage, Button voteButton) {
        if (votesCast >= MAX_VOTES) {
            new AlertDialog.Builder(this)
                    .setTitle("Vote Limit Reached")
                    .setMessage("⚠ You can only cast " + MAX_VOTES + " votes.")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        // Prevent double voting for same candidate
        if (dbHelper.hasUserVotedForCandidate(rollNumber, "Department Representative", candidateId)) {
            new AlertDialog.Builder(this)
                    .setTitle("Already Voted")
                    .setMessage("You already voted for " + candidateName)
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Vote Submitted")
                .setMessage("✅ You have successfully voted for " + candidateName)
                .setPositiveButton("OK", (dialog, which) -> {
                    voteButton.setEnabled(false);
                    voteButton.setText("Voted");
                    votesCast++;
                    updateVotesRemaining();

                    // Save in DB
                    dbHelper.saveVote(
                            rollNumber,
                            "Department Representative", // fixed position
                            candidateId,
                            candidateName,
                            "", // no party for DRs
                            candidateImage
                    );

                    if (votesCast >= MAX_VOTES) {
                        disableAllVoteButtons();
                    }
                })
                .setCancelable(false)
                .show();
    }

    private void loadVotesFromDB() {
        votesCast = dbHelper.getUserVoteCountByPosition(rollNumber, "Department Representative");

        // Disable buttons if already voted for them
        if (dbHelper.hasUserVotedForCandidate(rollNumber, "Department Representative", "DR-1")) {
            voteButton1.setEnabled(false);
            voteButton1.setText("Voted");
        }
        if (dbHelper.hasUserVotedForCandidate(rollNumber, "Department Representative", "DR-2")) {
            voteButton2.setEnabled(false);
            voteButton2.setText("Voted");
        }
        if (dbHelper.hasUserVotedForCandidate(rollNumber, "Department Representative", "DR-3")) {
            voteButton3.setEnabled(false);
            voteButton3.setText("Voted");
        }
        if (dbHelper.hasUserVotedForCandidate(rollNumber, "Department Representative", "DR-4")) {
            voteButton4.setEnabled(false);
            voteButton4.setText("Voted");
        }
        if (voteButton5 != null && dbHelper.hasUserVotedForCandidate(rollNumber, "Department Representative", "DR-5")) {
            voteButton5.setEnabled(false);
            voteButton5.setText("Voted");
        }

        // If already cast 3 votes, lock all
        if (votesCast >= MAX_VOTES) {
            disableAllVoteButtons();
        }

        updateVotesRemaining();
    }

    private void disableAllVoteButtons() {
        voteButton1.setEnabled(false);
        voteButton2.setEnabled(false);
        voteButton3.setEnabled(false);
        voteButton4.setEnabled(false);
        if (voteButton5 != null) voteButton5.setEnabled(false);
    }

    private void updateVotesRemaining() {
        txtVotesRemaining.setText("Votes Left: " + (MAX_VOTES - votesCast));
    }
}
