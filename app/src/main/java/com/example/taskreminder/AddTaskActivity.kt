package com.example.taskreminder

import android.app.Activity
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import java.util.Calendar

class AddTaskActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val etTitre = findViewById<EditText>(R.id.etTitre)
        val etEcheance = findViewById<EditText>(R.id.etEcheance)
        val spPriorite = findViewById<Spinner>(R.id.spPriorite)

        // Liste des priorités dans le Spinner
        val priorites = listOf("haute", "moyenne", "basse")
        spPriorite.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_dropdown_item, priorites
        )
        spPriorite.setSelection(1) // "moyenne" par défaut

        // Sélecteur de date
        etEcheance.setOnClickListener {
            val c = Calendar.getInstance()
            DatePickerDialog(
                this,
                { _, annee, mois, jour ->
                    etEcheance.setText(
                        String.format("%04d-%02d-%02d", annee, mois + 1, jour)
                    )
                },
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        findViewById<Button>(R.id.btnEnregistrer).setOnClickListener {
            val titre = etTitre.text.toString().trim()
            val echeance = etEcheance.text.toString().trim()
            val priorite = spPriorite.selectedItem.toString()

            if (titre.isEmpty()) {
                Toast.makeText(this, "Le titre est obligatoire", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (echeance.isEmpty()) {
                Toast.makeText(this, "Choisissez une échéance", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val db = DBHelper(this)
            val id = db.ajouterTache(Tache(titre, echeance, priorite))
            db.close()

            if (id != -1L) {
                Toast.makeText(this, "Tâche ajoutée : $titre", Toast.LENGTH_SHORT).show()
                finish() // retour à la liste
            } else {
                Toast.makeText(this, "Erreur lors de l’enregistrement", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.btnAnnuler).setOnClickListener { finish() }
    }
}