package com.example.mynotes.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.mynotes.R;
import com.example.mynotes.models.Note;

import java.util.ArrayList;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Note> notes;
    private LayoutInflater inflater;

    // Constructeur
    public NoteAdapter(Context context, ArrayList<Note> notes) {
        this.context = context;
        this.notes = notes;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        // Réutilisation des vues (pattern ViewHolder)
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.note_item, parent, false);
            holder = new ViewHolder();
            holder.nomTextView = convertView.findViewById(R.id.noteNom);
            holder.dateTextView = convertView.findViewById(R.id.noteDate);
            holder.prioriteTextView = convertView.findViewById(R.id.notePriorite);
            holder.priorityBar = convertView.findViewById(R.id.priorityBar);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Récupération de la note actuelle
        Note note = notes.get(position);

        // Remplissage des données
        holder.nomTextView.setText(note.getNom());
        holder.dateTextView.setText(note.getDate());
        holder.prioriteTextView.setText(note.getPriorite());

        // Couleur selon la priorité
        int couleur = note.getCouleurPriorite();
        holder.priorityBar.setBackgroundColor(couleur);
        holder.prioriteTextView.setBackgroundColor(couleur);

        return convertView;
    }

    // ViewHolder pour optimiser les performances
    static class ViewHolder {
        TextView nomTextView;
        TextView dateTextView;
        TextView prioriteTextView;
        View priorityBar;
    }

    // Méthode pour mettre à jour la liste
    public void updateNotes(ArrayList<Note> newNotes) {
        this.notes = newNotes;
        notifyDataSetChanged();
    }
}