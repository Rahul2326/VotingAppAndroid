package com.example.votingapp;



import android.content.Context;

import android.content.Intent;

import android.util.Log;

import android.view.LayoutInflater;

import android.view.View;

import android.view.ViewGroup;

import android.widget.ImageView;

import android.widget.RadioButton;

import android.widget.TextView;

import android.widget.Toast;



import androidx.annotation.NonNull;

import androidx.recyclerview.widget.RecyclerView;



import java.util.List;



public class CandidatesAdapter extends RecyclerView.Adapter<CandidatesAdapter.CandidateViewHolder> {



    private Context context;

    private List<CandidatesList> candidatesList;

    private String userRollNumber, positionType;

    private DataBaseHelper dbHelper;

    private OnVoteClickListener voteClickListener;

    private int selectedPosition = -1;



    public interface OnVoteClickListener {

        void onVoteCasted(int candidateId, String candidateName, String partyName);

    }



    public CandidatesAdapter(Context context, List<CandidatesList> candidatesList,

                             String userRollNumber, String positionType,

                             DataBaseHelper dbHelper, OnVoteClickListener listener) {

        this.context = context;

        this.candidatesList = candidatesList;

        this.userRollNumber = userRollNumber;

        this.positionType = positionType;

        this.dbHelper = dbHelper;

        this.voteClickListener = listener;

        String votedCandidateId = dbHelper.getUserVote(userRollNumber, positionType);

        if (votedCandidateId != null) {

            for (int i = 0; i < candidatesList.size(); i++) {

                if (String.valueOf(candidatesList.get(i).getId()).equals(votedCandidateId)) {

                    selectedPosition = i;

                    break;

                }

            }

        }

    }



    @NonNull

    @Override

    public CandidateViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.candidates, parent, false);

        return new CandidateViewHolder(view);

    }



    @Override

    public void onBindViewHolder(@NonNull CandidateViewHolder holder, int position) {

        CandidatesList current = candidatesList.get(position);

        holder.nameText.setText(current.getName());

        holder.partyText.setText(current.getPartyName());

        holder.logoImage.setImageResource(current.getLogoResId());

        holder.radioButton.setChecked(position == selectedPosition);

        holder.radioButton.setEnabled(!dbHelper.hasUserVoted(userRollNumber, positionType));

    }



    @Override

    public int getItemCount() {

        return candidatesList.size();

    }



    public class CandidateViewHolder extends RecyclerView.ViewHolder {

        TextView nameText, partyText;

        ImageView logoImage;

        RadioButton radioButton;



        public CandidateViewHolder(@NonNull View itemView) {

            super(itemView);

            nameText = itemView.findViewById(R.id.candidate_name_text_view);

            partyText = itemView.findViewById(R.id.university_name_text_view);

            logoImage = itemView.findViewById(R.id.candidate_image_view);

            radioButton = itemView.findViewById(R.id.candidate_selection_radio_button);



            radioButton.setOnClickListener(v -> {

                int currentPosition = getAdapterPosition();

                if (currentPosition == RecyclerView.NO_POSITION) return;



                if (dbHelper.hasUserVoted(userRollNumber, positionType)) {

                    Toast.makeText(context, "You have already voted for " + positionType, Toast.LENGTH_SHORT).show();

                    notifyDataSetChanged();

                    return;

                }



                int previousSelectedPosition = selectedPosition;

                selectedPosition = currentPosition;

                if (previousSelectedPosition != -1) {

                    notifyItemChanged(previousSelectedPosition);

                }

                notifyItemChanged(selectedPosition);



                CandidatesList clickedCandidate = candidatesList.get(currentPosition);

                dbHelper.saveVote(

                        userRollNumber,

                        positionType,

                        String.valueOf(clickedCandidate.getId()),

                        clickedCandidate.getName(),

                        clickedCandidate.getPartyName(),

                        clickedCandidate.getLogoResId()

                );



                try {

                    Intent intent = new Intent(context, vote_confirmation.class);

                    intent.putExtra("CANDIDATE_NAME", clickedCandidate.getName());

                    intent.putExtra("PARTY_NAME", clickedCandidate.getPartyName());

                    intent.putExtra("CANDIDATE_LOGO_RES_ID", clickedCandidate.getLogoResId());

                    intent.putExtra("ROLL_NUMBER", userRollNumber); // Pass roll number

                    context.startActivity(intent);

                    Log.d("CandidatesAdapter", "Started vote_confirmation for " + clickedCandidate.getName());

                } catch (Exception e) {

                    Log.e("CandidatesAdapter", "Error starting vote_confirmation: " + e.getMessage());

                    Toast.makeText(context, "Error navigating to confirmation", Toast.LENGTH_LONG).show();

                }



                if (voteClickListener != null) {

                    voteClickListener.onVoteCasted(

                            clickedCandidate.getId(),

                            clickedCandidate.getName(),

                            clickedCandidate.getPartyName()

                    );

                }

            });

        }

    }

}