package com.example.votingapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DR_Adapter extends RecyclerView.Adapter<DR_Adapter.DrViewHolder> {

    private List<Vote> drVotes;

    public DR_Adapter(List<Vote> drVotes) {
        this.drVotes = drVotes;
    }

    @NonNull
    @Override
    public DrViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.dr_card, parent, false);
        return new DrViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DrViewHolder holder, int position) {
        Vote vote = drVotes.get(position);
        holder.tvDRName.setText(vote.getCandidateName());
        holder.tvDRRole.setText(vote.getPosition());
        try {
            holder.imgDRPhoto.setImageResource(vote.getPartyLogoResId());
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Set the image if you have a way to store/retrieve candidate photos
        // holder.imgDRPhoto.setImageResource(vote.getCandidatePhotoResId());
    }

    @Override
    public int getItemCount() {
        return drVotes.size();
    }

    static class DrViewHolder extends RecyclerView.ViewHolder {
        ImageView imgDRPhoto;
        TextView tvDRName;
        TextView tvDRRole;

        public DrViewHolder(@NonNull View itemView) {
            super(itemView);
            imgDRPhoto = itemView.findViewById(R.id.imgDRPhoto);
            tvDRName = itemView.findViewById(R.id.tvDRName);
            tvDRRole = itemView.findViewById(R.id.tvDRRole);
        }
    }
}