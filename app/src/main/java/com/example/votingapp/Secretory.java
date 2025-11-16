package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class Secretory extends AppCompatActivity {

    private RecyclerView candidatesRecyclerView;
    private CandidatesAdapter candidateAdapter;
    private List<CandidatesList> candidateList;
    private DataBaseHelper dbHelper;
    private String userRollNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_secreatory);

        // Get roll number from login intent
        Intent intent = getIntent();
        userRollNumber = intent.getStringExtra("ROLL_NUMBER");

        dbHelper = new DataBaseHelper(this);

        candidatesRecyclerView = findViewById(R.id.candidates_recycler_view);
        candidatesRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        prepareCandidateData();

        // The correct CandidatesAdapter constructor with the vote listener
        candidateAdapter = new CandidatesAdapter(
                this,
                candidateList,
                userRollNumber,
                "Secretary",
                dbHelper,
                (candidateId, candidateName, partyName) -> {
                    // This is the vote cast callback from the adapter
                    Toast.makeText(this, "Vote cast for " + candidateName, Toast.LENGTH_SHORT).show();
                    finish();
                });

        candidatesRecyclerView.setAdapter(candidateAdapter);
    }

    private void prepareCandidateData() {
        candidateList = new ArrayList<>();
        // Fixed: Added a unique integer ID to each candidate
        candidateList.add(new CandidatesList(10, "Abhishek Dagar", "SOPU", R.drawable.sopu));
        candidateList.add(new CandidatesList(11, "Jatin Dagar ", "ISO", R.drawable.iso));
        candidateList.add(new CandidatesList(12, "Komal Preet Kaur", "ASAP", R.drawable.asap));
        candidateList.add(new CandidatesList(13, "Sahil Jangra", "", R.drawable.hsa));
        candidateList.add(new CandidatesList(14, "Vishesh Anand Dhaka", "INSO", R.drawable.inso));
        candidateList.add(new CandidatesList(15, "NOTA", "None of the above", R.drawable.ic_nota));
    }
}