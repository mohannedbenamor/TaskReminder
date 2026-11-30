package com.example.taskreminder

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import org.json.JSONObject

class TasksActivity : Activity() {

    private lateinit var db: DBHelper
    private lateinit var listView: ListView
    private var taches: List<Tache> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tasks)
        db = DBHelper(this)
        listView = findViewById(R.id.listViewTaches)

        findViewById<Button>(R.id.btnAjouter).setOnClickListener {
            startActivity(Intent(this, AddTaskActivity::class.java))
        }
        findViewById<Button>(R.id.btnDone).setOnClickListener {
            startActivity(Intent(this, DoneActivity::class.java))
        }

        // Clic : marquer terminée
        listView.setOnItemClickListener { _, _, position, _ ->
            val t = taches[position]
            val ok = db.marquerTerminee(t) != -1L
            if (ok && t.id != null) {
                db.supprimerTache(t.id)   // une tâche ajoutée disparaît de la liste
                chargerListe()
            }
            Toast.makeText(
                this,
                if (ok) "Tâche terminée : ${t.titre}" else "Erreur d’enregistrement",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Appui long : supprimer (uniquement les tâches ajoutées)
        listView.setOnItemLongClickListener { _, _, position, _ ->
            val t = taches[position]
            if (t.id == null) {
                Toast.makeText(this, "Les tâches du JSON ne peuvent pas être supprimées", Toast.LENGTH_SHORT).show()
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Supprimer la tâche ?")
                    .setMessage(t.titre)
                    .setPositiveButton("Supprimer") { _, _ ->
                        db.supprimerTache(t.id)
                        chargerListe()
                        Toast.makeText(this, "Tâche supprimée", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Annuler", null)
                    .show()
            }
            true
        }
    }

    // Rechargée à chaque retour sur l’écran (après ajout / suppression)
    override fun onResume() {
        super.onResume()
        chargerListe()
    }

    private fun chargerListe() {
        taches = (lireTachesDepuisJSON() + db.listerTaches())
            .sortedBy { it.echeance }
        listView.adapter = TacheAdapter(this, taches)
    }

    private fun lireTachesDepuisJSON(): List<Tache> {
        val texte = assets.open("taches.json").bufferedReader().use { it.readText() }
        val tableau = JSONObject(texte).getJSONArray("taches")
        val liste = mutableListOf<Tache>()
        for (i in 0 until tableau.length()) {
            val o = tableau.getJSONObject(i)
            liste.add(Tache(o.getString("titre"), o.getString("echeance"), o.getString("priorite")))
        }
        return liste
    }

    override fun onDestroy() { db.close(); super.onDestroy() }
}