package com.example.mathquiz_ahlam_ben_imran;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants de l'interface
    private TextView textNombre1;
    private TextView textNombre2;
    private TextView textResultat;
    private Button btnAddition;
    private Button btnSoustraction;
    private Button btnMultiplication;
    private Button btnGenerer;

    // Variables pour stocker les nombres générés
    private int nombre1;
    private int nombre2;

    // Générateur de nombres aléatoires
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation du générateur aléatoire
        random = new Random();

        // Récupération des vues depuis le layout
        initializeViews();

        // Génération des premiers nombres au démarrage
        genererNombres();

        // Configuration des événements des boutons
        setupButtonListeners();
    }

    /**
     * Initialise toutes les vues de l'interface
     */
    private void initializeViews() {
        textNombre1 = findViewById(R.id.nombre1);
        textNombre2 = findViewById(R.id.nombre2);
        textResultat = findViewById(R.id.resultat);
        btnAddition = findViewById(R.id.btnAddition);
        btnSoustraction = findViewById(R.id.btnSoustraction);
        btnMultiplication = findViewById(R.id.btnMultiplication);
        btnGenerer = findViewById(R.id.btnGenerer);
    }

    /**
     * Configure les écouteurs d'événements pour tous les boutons
     */
    private void setupButtonListeners() {
        // Bouton Addition
        btnAddition.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculerResultat('+');
            }
        });

        // Bouton Soustraction
        btnSoustraction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculerResultat('-');
            }
        });

        // Bouton Multiplication
        btnMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculerResultat('*');
            }
        });

        // Bouton Générer
        btnGenerer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genererNombres();
                // Réinitialiser l'affichage du résultat
                textResultat.setText(R.string.resultat_initial);
            }
        });
    }

    /**
     * Génère deux nombres aléatoires entre 111 et 999
     * et les affiche dans les TextView
     */
    private void genererNombres() {
        // Génération de deux nombres entre 111 et 999
        // random.nextInt(889) génère un nombre entre 0 et 888
        // On ajoute 111 pour obtenir un nombre entre 111 et 999
        nombre1 = random.nextInt(889) + 111;
        nombre2 = random.nextInt(889) + 111;

        // Affichage des nombres dans les TextView
        textNombre1.setText(String.valueOf(nombre1));
        textNombre2.setText(String.valueOf(nombre2));
    }

    /**
     * Calcule et affiche le résultat selon l'opération choisie
     * @param operation Le symbole de l'opération (+, -, *)
     */
    private void calculerResultat(char operation) {
        int resultat = 0;
        String operationSymbol = "";

        // Calcul selon l'opération
        switch (operation) {
            case '+':
                resultat = nombre1 + nombre2;
                operationSymbol = "+";
                break;
            case '-':
                resultat = nombre1 - nombre2;
                operationSymbol = "−";
                break;
            case '*':
                resultat = nombre1 * nombre2;
                operationSymbol = "×";
                break;
        }

        // Affichage du résultat avec l'opération complète
        String affichage = nombre1 + " " + operationSymbol + " " + nombre2 + " = " + resultat;
        textResultat.setText(affichage);
    }
}