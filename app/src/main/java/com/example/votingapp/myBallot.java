package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class myBallot extends AppCompatActivity {

    private static final String TAG = "MyBallot";
    private LinearLayout ballotContainer;
    private DataBaseHelper db;
    private String userName;
    private String rollNumber;
    private List<Vote> votes = new ArrayList<>(); // Store user votes

    private RecyclerView drRecyclerView;
    private TextView tvDRSectionTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_ballot);

        ballotContainer = findViewById(R.id.ballotContainer);
        db = new DataBaseHelper(this);
        Button btnConfirm = findViewById(R.id.btnDone);

        drRecyclerView = findViewById(R.id.drRecyclerView);
        tvDRSectionTitle = findViewById(R.id.tvDRSectionTitle);

        // ✅ Setup horizontal RecyclerView
        drRecyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        // ✅ Get roll number from intent
        rollNumber = getIntent().getStringExtra("ROLL_NUMBER");
        if (rollNumber == null || rollNumber.isEmpty()) {
            Log.w(TAG, "ROLL_NUMBER missing, using fallback");
            rollNumber = "2434152"; // fallback for testing
        }

        // ✅ Load votes AFTER rollNumber is set
        loadUserVotes();

        // Confirm button click
        btnConfirm.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("ROLL_NUMBER", rollNumber);
            resultIntent.putExtra("USER_NAME", userName);
            setResult(RESULT_OK, resultIntent); // send data back
            finish(); // close myBallot activity
        });

    }

    private void loadUserVotes() {
        try {
            votes = db.getAllUserVotesDetailed(rollNumber);
            ballotContainer.removeAllViews();

            if (votes == null || votes.isEmpty()) {
                TextView emptyView = new TextView(this);
                emptyView.setText("You have not voted yet.");
                emptyView.setTextSize(18);
                ballotContainer.addView(emptyView);
                Log.d(TAG, "No votes found for roll number " + rollNumber);
                return;
            }

            // ✅ Split DR votes and other votes
            List<Vote> drVotes = new ArrayList<>();
            List<Vote> otherVotes = new ArrayList<>();

            for (Vote vote : votes) {
                if (vote.getPosition() != null &&
                        vote.getPosition().startsWith("Department Representative")) {
                    drVotes.add(vote);
                } else {
                    otherVotes.add(vote);
                }
            }

            // ✅ Show DR votes in horizontal RecyclerView
            if (!drVotes.isEmpty()) {
                tvDRSectionTitle.setVisibility(View.VISIBLE);
                drRecyclerView.setVisibility(View.VISIBLE);

                DR_Adapter adapter = new DR_Adapter(drVotes);
                drRecyclerView.setAdapter(adapter);
            }

            // ✅ Show other votes in vertical container
            for (Vote vote : otherVotes) {
                View voteView = LayoutInflater.from(this).inflate(R.layout.ballot_card, ballotContainer, false);

                TextView txtPosition = voteView.findViewById(R.id.tvRole);
                TextView txtCandidate = voteView.findViewById(R.id.tvCandidate);
                TextView txtParty = voteView.findViewById(R.id.tvParty);
                ImageView imgLogo = voteView.findViewById(R.id.imgPartyLogo);

                txtPosition.setText(vote.getPosition());
                txtCandidate.setText(vote.getCandidateName());
                txtParty.setText(vote.getPartyName());

                try {
                    imgLogo.setImageResource(vote.getPartyLogoResId());
                } catch (Exception e) {
                    Log.e(TAG, "Error setting logo for " + vote.getCandidateName(), e);
                }

                ballotContainer.addView(voteView);
            }

        } catch (Exception e) {
            Log.e(TAG, "Error loading votes: " + e.getMessage(), e);
            Toast.makeText(this, "Error loading your ballot.", Toast.LENGTH_SHORT).show();
        }
    }
}