package com.example.votingapp;

public class CandidatesList {
    private int id;
    private String name;
    private String partyName;
    private int logoResId;  // store drawable resource id for party logo

    public CandidatesList(int id, String name, String partyName, int logoResId) {
        this.id = id;
        this.name = name;
        this.partyName = partyName;
        this.logoResId = logoResId;
    }

    // --- Getters ---
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPartyName() {
        return partyName;
    }

    public int getLogoResId() {
        return logoResId;
    }

    // --- Optional Setters (only if you need to update values later) ---
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public void setLogoResId(int logoResId) {
        this.logoResId = logoResId;
    }
}