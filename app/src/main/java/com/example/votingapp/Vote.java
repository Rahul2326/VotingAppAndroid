package com.example.votingapp;
public class Vote {
    private String position;
    private String candidateName;
    private String partyName;
    private int partyLogoResId;

    public Vote(String position, String candidateName, String partyName, int partyLogoResId) {
        this.position = position;
        this.candidateName = candidateName;
        this.partyName = partyName;
        this.partyLogoResId = partyLogoResId;
    }

    public int getPartyLogoResId() { return partyLogoResId; }
    public String getCandidateName() { return candidateName; }
    public String getPartyName() { return partyName; }
    public String getPosition() { return position; }
}
