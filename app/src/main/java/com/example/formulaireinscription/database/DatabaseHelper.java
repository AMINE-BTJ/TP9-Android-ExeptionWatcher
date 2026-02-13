package com.example.formulaireinscription.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String dbname = "Utilisateur.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, dbname, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE Utilisateur (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "age INTEGER NOT NULL, " +
                "nom TEXT NOT NULL, " +
                "email TEXT UNIQUE NOT NULL,"+
                "password TEXT NOT NULL)";

        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Utilisateur");
        onCreate(db);
    }
}
