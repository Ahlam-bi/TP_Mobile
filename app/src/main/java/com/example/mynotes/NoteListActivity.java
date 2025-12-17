package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.adapters.NoteAdapter;
import com.example.mynotes.models.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {
    private ListView listViewNotes;
    private FloatingActionButton btnAddNote;
    private TextView emptyTextView;
    private NoteAdapter adapter;
    private ArrayList<Note> notesList;

    private static final int REQUEST_ADD_NOTE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        // Initialisation des vues
        listViewNotes = findViewById(R.id.listViewNotes);
        btnAddNote = findViewById(R.id.btnAddNote);
        emptyTextView = findViewById(R.id.emptyTextView);

        // Initialisation de la liste des notes
        notesList = new ArrayList<>();

        // Ajout de notes de démonstration (optionnel - à retirer en production)
        ajouterNotesDemonstration();

        // Configuration de l'adaptateur
        adapter = new NoteAdapter(this, notesList);
        listViewNotes.setAdapter(adapter);

        // Afficher/Masquer le message "liste vide"
        updateEmptyView();

        // Gestionnaire de clic sur le bouton Ajouter
        btnAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
                startActivityForResult(intent, REQUEST_ADD_NOTE);
            }
        });

        // Gestionnaire de clic sur un item de la liste
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note noteSelectionnee = notesList.get(position);

                // Lancer l'activité de détails avec les données de la note
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);
                intent.putExtra("note", noteSelectionnee);
                startActivity(intent);
            }
        });
    }

    // Méthode appelée quand on revient de AddNoteActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_ADD_NOTE && resultCode == RESULT_OK && data != null) {
            // Récupération de la nouvelle note
            Note nouvelleNote = data.getParcelableExtra("nouvelle_note");
            if (nouvelleNote != null) {
                notesList.add(nouvelleNote);
                adapter.notifyDataSetChanged();
                updateEmptyView();
            }
        }
    }

    // Mettre à jour l'affichage du message "liste vide"
    private void updateEmptyView() {
        if (notesList.isEmpty()) {
            emptyTextView.setVisibility(View.VISIBLE);
            listViewNotes.setVisibility(View.GONE);
        } else {
            emptyTextView.setVisibility(View.GONE);
            listViewNotes.setVisibility(View.VISIBLE);
        }
    }

    // Méthode pour ajouter des notes de démonstration (à retirer en production)
    private void ajouterNotesDemonstration() {
        notesList.add(new Note("Réunion projet", "Discuter des objectifs Q1", "15/12/2024", "Haute"));
        notesList.add(new Note("Courses", "Acheter fruits et légumes", "17/12/2024", "Moyenne"));
        notesList.add(new Note("Lecture", "Finir le livre sur Android", "20/12/2024", "Basse"));
    }
}