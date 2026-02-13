package com.example.formulaireinscription.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.formulaireinscription.database.DAO;
import com.example.formulaireinscription.models.Utilisateur;
import com.example.formulaireinscription.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class SignUpActivity extends AppCompatActivity {
    private TextInputLayout tilNom, tilAge, tilEmail, tilPassword;
    private TextInputEditText etNom, etAge, etEmail, etPassword;
    private Button btnValider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        tilNom = findViewById(R.id.tilNom);
        tilAge = findViewById(R.id.tilAge);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);

        etNom = findViewById(R.id.etNom);
        etAge = findViewById(R.id.etAge);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnValider = findViewById(R.id.btnValider);

        etNom.addTextChangedListener(watcher);
        etAge.addTextChangedListener(watcher);
        etEmail.addTextChangedListener(watcher);
        etPassword.addTextChangedListener(watcher);

        btnValider.setOnClickListener(v -> validerFormulaire());
    }
    private final TextWatcher watcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            verifierFormulaire();
        }
        public void afterTextChanged(Editable s) {}
    };
    private void verifierFormulaire() {
        boolean isValid = true;

        String nom = etNom.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (nom.isEmpty()) {
            tilNom.setError("Nom obligatoire");
            isValid = false;
        } else {
            tilNom.setError(null);
        }

        try {
            if (ageStr.isEmpty()) {
                tilAge.setError("Âge obligatoire");
                isValid = false;
            } else {
                int age = Integer.parseInt(ageStr);
                if (age < 0 || age > 120) {
                    tilAge.setError("Âge invalide (0-120)");
                    isValid = false;
                } else {
                    tilAge.setError(null);
                }
            }
        } catch (NumberFormatException e) {
            tilAge.setError("Format numérique invalide");
            isValid = false;
        }

        if (email.isEmpty()) {
            tilEmail.setError("Email obligatoire");
            isValid = false;
        } else if (!email.contains("@")) {
            tilEmail.setError("Email invalide (manque @)");
            isValid = false;
        } else {
            tilEmail.setError(null);
        }

        if (password.length() < 6) {
            tilPassword.setError("Minimum 6 caractères");
            isValid = false;
        } else {
            tilPassword.setError(null);
        }

        btnValider.setEnabled(isValid);
    }
    private void validerFormulaire() {
        try {
            String nom = etNom.getText().toString();
            int age = Integer.parseInt(etAge.getText().toString());
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            Utilisateur Utilisateur  = new Utilisateur(age, nom, email, password);
            DAO dao = new DAO(this);

            if (dao.insertUtilisateur(Utilisateur)) {
                Toast.makeText(this, "Inscription réussie !", Toast.LENGTH_LONG).show();
                finish(); // Retour à l'accueil
            } else {
                Toast.makeText(this, "Erreur : Email déjà utilisé", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            // Filet de sécurité global (Try/Catch global demandé par le TP)
            Toast.makeText(this, "Une erreur inattendue est survenue : " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}