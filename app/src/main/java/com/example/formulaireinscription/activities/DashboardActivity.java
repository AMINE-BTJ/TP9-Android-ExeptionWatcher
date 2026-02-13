package com.example.formulaireinscription.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.formulaireinscription.R;
import com.example.formulaireinscription.database.DAO;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        Button btnLogout = findViewById(R.id.btnLogout);

        String email = getIntent().getStringExtra("USER_EMAIL");
        if (email == null) {
            Toast.makeText(this, "Erreur de récupération de l'email", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        DAO dao = new DAO(this);
        String nom = dao.getUserName(email);

        tvWelcome.setText("Bonjour " + nom + " !");

        btnLogout.setOnClickListener(v -> finish());

    }
}