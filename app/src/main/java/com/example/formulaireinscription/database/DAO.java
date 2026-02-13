package com.example.formulaireinscription.database;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.example.formulaireinscription.database.DatabaseHelper;
import com.example.formulaireinscription.models.Utilisateur;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DAO {
    DatabaseHelper helper;
    SQLiteDatabase db;
    public DAO(Context context) {
        helper = new DatabaseHelper(context);
        db = helper.getWritableDatabase();
    }
    public boolean insertUtilisateur(Utilisateur uti) {
        ContentValues values = new ContentValues();
        values.put("age", uti.getAge());
        values.put("nom", uti.getNom());
        values.put("email", uti.getEmail());
        values.put("password", uti.getPassword());
        long result=db.insert("Utilisateur", null, values);
        return result != -1;
    }
    public boolean checkLogin(String email, String password) {
        Cursor cursor = db.rawQuery("SELECT * FROM Utilisateur WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public String getUserName(String email) {
        Cursor cursor = db.rawQuery("SELECT nom FROM Utilisateur WHERE email=?", new String[]{email});
        if (cursor.moveToFirst()) {
            String nom = cursor.getString(0);
            cursor.close();
            return nom;
        }
        return "Utilisateur";
    }

}
