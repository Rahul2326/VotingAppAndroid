package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class President extends AppCompatActivity {

    private static final String TAG = "PresidentActivity";
    private RecyclerView candidatesRecyclerView;
    private CandidatesAdapter candidateAdapter;
    private List<CandidatesList> candidateList;
    private DataBaseHelper dbHelper;
    private String userRollNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_president);

        Log.d(TAG, "President activity created");

        Intent intent = getIntent();
        userRollNumber = intent.getStringExtra("ROLL_NUMBER");

        if (userRollNumber == null) {
            Log.e(TAG, "User roll number is null!");
            Toast.makeText(this, "Error: User not identified", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        Log.d(TAG, "User roll number: " + userRollNumber);

        try {
            dbHelper = new DataBaseHelper(this);
            candidatesRecyclerView = findViewById(R.id.candidates_recycler_view);
            candidatesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

            prepareCandidateData();

            candidateAdapter = new CandidatesAdapter(
                    this,
                    candidateList,
                    userRollNumber,
                    "President",
                    dbHelper,
                    (candidateId, candidateName, partyName) -> {
                        // The adapter starts the new activity; we just finish this one.
                        finish();
                    });

            candidatesRecyclerView.setAdapter(candidateAdapter);
            Log.d(TAG, "Adapter set successfully");
        } catch (Exception e) {
            Log.e(TAG, "Error in President activity: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "Error loading candidates", Toast.LENGTH_SHORT).show();
        }
    }

    private void prepareCandidateData() {
        candidateList = new ArrayList<>();
        candidateList.add(new CandidatesList(1, "Sumit Sharma", "Student Front", R.drawable.sf));
        candidateList.add(new CandidatesList(2, "Parabjot Singh Gill", "NSUI", R.drawable.nsui));
        candidateList.add(new CandidatesList(3, "Mankirat Singh Mann", "ASAP", R.drawable.asap));
        candidateList.add(new CandidatesList(4, "Gaurav Veer Sohal", "AVBP", R.drawable.avbp));
        candidateList.add(new CandidatesList(5, "Seerat", "SOI", R.drawable.soi));
        candidateList.add(new CandidatesList(6, "Ardas Kaur", "SOPU", R.drawable.sopu));
        candidateList.add(new CandidatesList(7, "Jobanpreet Singh", "PSU", R.drawable.psu));
        candidateList.add(new CandidatesList(8, "Navneet Kaur", "ASF", R.drawable.asf));
        candidateList.add(new CandidatesList(9, "NOTA", "None of the above", R.drawable.ic_nota));

        Log.d(TAG, "Prepared " + candidateList.size() + " candidates");
    }
}