package com.example.mynotes;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.models.Note;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddNoteActivity extends AppCompatActivity {
    private EditText editTextNom, editTextDescription, editTextDate;
    private Spinner spinnerPriorite;
    private Button btnEnregistrer, btnAnnuler, btnAjouterPhoto;

    private Calendar calendar;
    private String photoPath = "";
    private static final int REQUEST_PHOTO = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        // Initialisation des vues
        editTextNom = findViewById(R.id.editTextNom);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextDate = findViewById(R.id.editTextDate);
        spinnerPriorite = findViewById(R.id.spinnerPriorite);
        btnEnregistrer = findViewById(R.id.btnEnregistrer);
        btnAnnuler = findViewById(R.id.btnAnnuler);
        btnAjouterPhoto = findViewById(R.id.btnAjouterPhoto);

        calendar = Calendar.getInstance();

        // Configuration du Spinner de priorité
        setupPrioritySpinner();

        // Configuration du DatePicker
        setupDatePicker();

        // Bouton Enregistrer
        btnEnregistrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enregistrerNote();
            }
        });

        // Bouton Annuler
        btnAnnuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Retour à l'écran précédent
            }
        });

        // Bouton Ajouter Photo
        btnAjouterPhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddNoteActivity.this, PhotoActivity.class);
                startActivityForResult(intent, REQUEST_PHOTO);
            }
        });
    }

    // Configuration du Spinner avec les niveaux de priorité
    private void setupPrioritySpinner() {
        String[] priorites = {"Basse", "Moyenne", "Haute"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                priorites
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriorite.setAdapter(adapter);
        spinnerPriorite.setSelection(1); // Moyenne par défaut
    }

    // Configuration du DatePicker
    private void setupDatePicker() {
        // Afficher la date actuelle par défaut
        updateDateDisplay();

        editTextDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(
                        AddNoteActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                calendar.set(Calendar.YEAR, year);
                                calendar.set(Calendar.MONTH, month);
                                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                                updateDateDisplay();
                            }
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                ).show();
            }
        });
    }

    // Mettre à jour l'affichage de la date
    private void updateDateDisplay() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE);
        editTextDate.setText(sdf.format(calendar.getTime()));
    }

    // Méthode pour enregistrer la note
    private void enregistrerNote() {
        // Récupération des valeurs
        String nom = editTextNom.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String date = editTextDate.getText().toString().trim();
        String priorite = spinnerPriorite.getSelectedItem().toString();

        // Validation des champs
        if (nom.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un titre", Toast.LENGTH_SHORT).show();
            editTextNom.requestFocus();
            return;
        }

        if (description.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer une description", Toast.LENGTH_SHORT).show();
            editTextDescription.requestFocus();
            return;
        }

        if (date.isEmpty()) {
            Toast.makeText(this, "Veuillez sélectionner une date", Toast.LENGTH_SHORT).show();
            return;
        }

        // Création de la nouvelle note
        Note nouvelleNote = new Note(nom, description, date, priorite, photoPath);

        // Retour à l'activité principale avec la nouvelle note
        Intent resultIntent = new Intent();
        resultIntent.putExtra("nouvelle_note", nouvelleNote);
        setResult(RESULT_OK, resultIntent);
        finish();

        Toast.makeText(this, "Note enregistrée avec succès", Toast.LENGTH_SHORT).show();
    }

    // Réception du résultat de PhotoActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_PHOTO && resultCode == RESULT_OK && data != null) {
            photoPath = data.getStringExtra("photo_path");
            if (photoPath != null && !photoPath.isEmpty()) {
                Toast.makeText(this, "Photo ajoutée", Toast.LENGTH_SHORT).show();
                btnAjouterPhoto.setText("📷 Photo ajoutée ✓");
            }
        }
    }
}