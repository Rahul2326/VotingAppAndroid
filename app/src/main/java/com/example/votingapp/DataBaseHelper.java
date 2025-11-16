package com.example.votingapp;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBaseHelper extends SQLiteOpenHelper {
    private static final String TAG = "DataBaseHelper";
    private static final String DATABASE_NAME = "Voters.db";
    private static final int DATABASE_VERSION = 4;
    private static final String TABLE_AUTHORIZED_USERS = "authorized_users";
    private static final String COLUMN_AUTHORIZED_ID = "id";
    private static final String COLUMN_AUTHORIZED_ROLL_NUMBER = "roll_number";
    private static final String TABLE_REGISTERED_USERS = "registered_users";

    private static final String COLUMN_REGISTERED_ID = "id";
    private static final String COLUMN_REGISTERED_ROLL_NUMBER = "roll_number";
    private static final String COLUMN_REGISTERED_NAME = "name";
    private static final String COLUMN_REGISTERED_PASSWORD = "password";
   private static final String TABLE_VOTES = "votes";
    private static final String COLUMN_VOTE_ID = "id";
    private static final String COLUMN_VOTE_ROLL_NUMBER = "roll_number"; // who voted
    private static final String COLUMN_POSITION = "position"; // President, VP, etc.
    private static final String COLUMN_CANDIDATE_ID = "candidate_id"; // candidate id
    private static final String COLUMN_CANDIDATE_NAME = "candidate_name";
    private static final String COLUMN_PARTY_NAME = "party_name";
    private static final String COLUMN_LOGO = "logo_res_id";
    public DataBaseHelper(@Nullable Context context) {

        super(context, DATABASE_NAME, null, DATABASE_VERSION);

    }
    @Override

    public void onCreate(SQLiteDatabase db) {

        Log.d(TAG, "Creating authorized users table...");

        String CREATE_AUTHORIZED_USERS_TABLE = "CREATE TABLE " + TABLE_AUTHORIZED_USERS + "("

                + COLUMN_AUTHORIZED_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"

                + COLUMN_AUTHORIZED_ROLL_NUMBER + " TEXT UNIQUE)";

        db.execSQL(CREATE_AUTHORIZED_USERS_TABLE);
        Log.d(TAG, "Creating registered users table...");

        String CREATE_REGISTERED_USERS_TABLE = "CREATE TABLE " + TABLE_REGISTERED_USERS + "("

                + COLUMN_REGISTERED_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"

                + COLUMN_REGISTERED_ROLL_NUMBER + " TEXT UNIQUE,"

                + COLUMN_REGISTERED_NAME + " TEXT,"

                + COLUMN_REGISTERED_PASSWORD + " TEXT)";

        db.execSQL(CREATE_REGISTERED_USERS_TABLE);
        Log.d(TAG, "Creating votes table...");

        String CREATE_VOTES_TABLE = "CREATE TABLE " + TABLE_VOTES + "("

                + COLUMN_VOTE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "

                + COLUMN_VOTE_ROLL_NUMBER + " TEXT, "

                + COLUMN_POSITION + " TEXT, "

                + COLUMN_CANDIDATE_ID + " TEXT, "

                + COLUMN_CANDIDATE_NAME + " TEXT, "

                + COLUMN_PARTY_NAME + " TEXT, "

                + COLUMN_LOGO + " INTEGER)";

        db.execSQL(CREATE_VOTES_TABLE);
        insertInitialAuthorizedUsers(db);

        Log.d(TAG, "Database tables created successfully.");

    }
    private void insertInitialAuthorizedUsers(SQLiteDatabase db) {

        insertAuthorizedUser(db, "2434152");

        insertAuthorizedUser(db, "2434151");

        insertAuthorizedUser(db, "2434150");
        insertAuthorizedUser(db, "2434205");

        insertAuthorizedUser(db, "2434154");

        insertAuthorizedUser(db, "2434155");

        insertAuthorizedUser(db, "2434153");

        Log.d(TAG, "Initial authorized users inserted.");

    }
    private void insertAuthorizedUser(SQLiteDatabase db, String rollNumber) {

        ContentValues values = new ContentValues();

        values.put(COLUMN_AUTHORIZED_ROLL_NUMBER, rollNumber);

        db.insert(TABLE_AUTHORIZED_USERS, null, values);

    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        Log.d(TAG, "Upgrading database from version " + oldVersion + " to " + newVersion + ". Dropping old tables.");

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AUTHORIZED_USERS);

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REGISTERED_USERS);

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VOTES);

        onCreate(db);

    }
    public boolean isRollNumberAuthorized(String rollNumber) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_AUTHORIZED_USERS + " WHERE " + COLUMN_AUTHORIZED_ROLL_NUMBER + "=?",

                new String[]{rollNumber});

        boolean exists = cursor.getCount() > 0;

        cursor.close();

        db.close();

        return exists;

    }
    public boolean insertAuthorizedUser(String rollNumber) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COLUMN_AUTHORIZED_ROLL_NUMBER, rollNumber);

        long result = db.insert(TABLE_AUTHORIZED_USERS, null, values);

        db.close();

        return result != -1;

    }
    public boolean registerUser(String rollNumber, String name, String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COLUMN_REGISTERED_ROLL_NUMBER, rollNumber);

        values.put(COLUMN_REGISTERED_NAME, name);

        values.put(COLUMN_REGISTERED_PASSWORD, password);

        long result = db.insert(TABLE_REGISTERED_USERS, null, values);

        db.close();

        return result != -1;

    }
    public boolean checkUser(String rollNumber, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_REGISTERED_USERS +

                        " WHERE " + COLUMN_REGISTERED_ROLL_NUMBER + "=? AND " + COLUMN_REGISTERED_PASSWORD + "=?",

                new String[]{rollNumber, password});

        boolean valid = cursor.getCount() > 0;

        cursor.close();

        db.close();

        return valid;

    }
    public String getUserName(String rollNumber) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT " + COLUMN_REGISTERED_NAME +

                        " FROM " + TABLE_REGISTERED_USERS + " WHERE " + COLUMN_REGISTERED_ROLL_NUMBER + "=?",

                new String[]{rollNumber});

        String name = null;

        if (cursor.moveToFirst()) {
            name = cursor.getString(0);
        }
        cursor.close();
        db.close();
        return name;

    }
    public boolean saveVote(String rollNumber, String position,

                            String candidateId, String candidateName,

                            String partyName, int logoResId) {

        SQLiteDatabase db = this.getWritableDatabase();



        ContentValues values = new ContentValues();

        values.put(COLUMN_VOTE_ROLL_NUMBER, rollNumber);

        values.put(COLUMN_POSITION, position);

        values.put(COLUMN_CANDIDATE_ID, candidateId);

        values.put(COLUMN_CANDIDATE_NAME, candidateName);

        values.put(COLUMN_PARTY_NAME, partyName);

        values.put(COLUMN_LOGO, logoResId);



        long result = db.insert(TABLE_VOTES, null, values);

        db.close();

        return result != -1;

    }



// Has user already voted for this position?

    public boolean hasUserVoted(String rollNumber, String position) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_VOTES, null,

                COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_POSITION + "=?",

                new String[]{rollNumber, position}, null, null, null);

        boolean hasVoted = cursor.moveToFirst();

        cursor.close();

        db.close();

        return hasVoted;

    }



// Get candidateId user voted for (used in adapter to restore selection)

    public String getUserVote(String rollNumber, String position) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_VOTES,

                new String[]{COLUMN_CANDIDATE_ID},

                COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_POSITION + "=?",

                new String[]{rollNumber, position}, null, null, null);

        String candidateId = null;

        if (cursor.moveToFirst()) {

            candidateId = cursor.getString(0);

        }

        cursor.close();

        db.close();

        return candidateId;

    }



// New method to get the voted candidate's name for a specific position

    public String getUserVotedCandidateName(String rollNumber, String position) {

        SQLiteDatabase db = this.getReadableDatabase();

        String candidateName = null;



        Cursor cursor = db.query(TABLE_VOTES,

                new String[]{COLUMN_CANDIDATE_NAME},

                COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_POSITION + "=?",

                new String[]{rollNumber, position},

                null,

                null,

                null);



        if (cursor.moveToFirst()) {

            int candidateNameIndex = cursor.getColumnIndex(COLUMN_CANDIDATE_NAME);

            if (candidateNameIndex != -1) {

                candidateName = cursor.getString(candidateNameIndex);

            }

        }



        cursor.close();

        db.close();

        return candidateName;

    }



// This is the new method to count votes for a multi-vote position (like Department)

    public int getDepartmentVotesCast(String userRollNumber) {

        SQLiteDatabase db = this.getReadableDatabase();

        int count = 0;

        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_VOTES + " WHERE " + COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_POSITION + "=?", new String[]{userRollNumber, "Department"});

        if (cursor.moveToFirst()) {

            count = cursor.getInt(0);

        }

        cursor.close();

        db.close();

        return count;

    }



// This is the new method to check if a specific user has voted for a specific candidate

    public boolean hasUserVotedForCandidate(String userRollNumber, String positionType, String candidateId) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_VOTES + " WHERE " + COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_POSITION + "=? AND " + COLUMN_CANDIDATE_ID + "=?", new String[]{userRollNumber, positionType, candidateId});

        boolean exists = cursor.getCount() > 0;

        cursor.close();

        db.close();

        return exists;

    }



// This is the method we need to add to get all the votes.

    // Get all user votes as a list of Vote objects (for Ballot screen)
    public List<Vote> getAllUserVotesDetailed(String rollNumber) {
        SQLiteDatabase db = this.getReadableDatabase();
        List<Vote> votes = new ArrayList<>();

        Cursor cursor = db.query(TABLE_VOTES,
                new String[]{COLUMN_POSITION, COLUMN_CANDIDATE_NAME, COLUMN_PARTY_NAME, COLUMN_LOGO},
                COLUMN_VOTE_ROLL_NUMBER + "=?",
                new String[]{rollNumber},
                null, null, null);

        if (cursor.moveToFirst()) {
            do {
                int posIndex = cursor.getColumnIndex(COLUMN_POSITION);
                int nameIndex = cursor.getColumnIndex(COLUMN_CANDIDATE_NAME);
                int partyIndex = cursor.getColumnIndex(COLUMN_PARTY_NAME);
                int logoIndex = cursor.getColumnIndex(COLUMN_LOGO);

                if (posIndex != -1 && nameIndex != -1 && partyIndex != -1 && logoIndex != -1) {
                    String position = cursor.getString(posIndex);
                    String candidateName = cursor.getString(nameIndex);
                    String partyName = cursor.getString(partyIndex);
                    int logoResId = cursor.getInt(logoIndex);

                    // Map directly to your Vote model
                    votes.add(new Vote(position, candidateName, partyName, logoResId));
                }
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return votes;
    }

    // Count how many DR votes a user has already cast
    public int getUserVoteCountByPosition(String rollNumber, String position) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_VOTES + " WHERE " + COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_POSITION + "=?",
                new String[]{rollNumber, position}
        );

        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return count;
    }

    // Check if a user already voted for a specific candidate
    public boolean hasUserVotedFor(String rollNumber, String candidateId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT 1 FROM " + TABLE_VOTES + " WHERE " + COLUMN_VOTE_ROLL_NUMBER + "=? AND " + COLUMN_CANDIDATE_ID + "=?",
                new String[]{rollNumber, candidateId}
        );
        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }


}
