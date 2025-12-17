package com.example.mynotes;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.models.Note;

import java.io.File;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView detailNom, detailDescription, detailDate, detailPriorite;
    private ImageView detailPhoto;
    private LinearLayout photoContainer;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        // Initialisation des vues
        detailNom = findViewById(R.id.detailNom);
        detailDescription = findViewById(R.id.detailDescription);
        detailDate = findViewById(R.id.detailDate);
        detailPriorite = findViewById(R.id.detailPriorite);
        detailPhoto = findViewById(R.id.detailPhoto);
        photoContainer = findViewById(R.id.photoContainer);
        btnRetour = findViewById(R.id.btnRetour);

        // Récupération de la note passée en paramètre
        Note note = getIntent().getParcelableExtra("note");

        if (note != null) {
            afficherNote(note);
        }

        // Bouton Retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Retour à l'écran précédent
            }
        });
    }

    // Méthode pour afficher les détails de la note
    private void afficherNote(Note note) {
        detailNom.setText(note.getNom());
        detailDescription.setText(note.getDescription());
        detailDate.setText(note.getDate());
        detailPriorite.setText(note.getPriorite());

        // Couleur de la priorité
        int couleur = note.getCouleurPriorite();
        detailPriorite.setBackgroundColor(couleur);

        // Afficher la photo si elle existe
        String photoPath = note.getPhotoPath();
        if (photoPath != null && !photoPath.isEmpty()) {
            File photoFile = new File(photoPath);
            if (photoFile.exists()) {
                photoContainer.setVisibility(View.VISIBLE);
                detailPhoto.setImageBitmap(BitmapFactory.decodeFile(photoPath));
            }
        } else {
            photoContainer.setVisibility(View.GONE);
        }
    }

    // Support du bouton retour système
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}