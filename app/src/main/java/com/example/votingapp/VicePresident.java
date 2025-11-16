package com.example.votingapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class VicePresident extends AppCompatActivity {

    private RecyclerView candidatesRecyclerView;
    private CandidatesAdapter candidateAdapter;
    private List<CandidatesList> candidateList;
    private DataBaseHelper dbHelper;
    private String userRollNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vice_president);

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
                "Vice President",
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
        candidateList.add(new CandidatesList(16, "Ashmeet Singh", "SAATH", R.drawable.sath));
        candidateList.add(new CandidatesList(17, "Naveen Kumar", "AVBP Front", R.drawable.avbp));
        candidateList.add(new CandidatesList(18, "Jatin Kamboj", "USO", R.drawable.uso));
        candidateList.add(new CandidatesList(19, "Navdeep Singh", "", R.drawable.hsra));
        candidateList.add(new CandidatesList(20, "Esha Chander", "City Polytechnic Institute", R.drawable.sopu));
        candidateList.add(new CandidatesList(21, "NOTA", "None of the above", R.drawable.ic_nota));
    }
}