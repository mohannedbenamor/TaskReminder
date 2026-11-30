package com.example.taskreminder

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "taskreminder.db", null, 2) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE taches (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titre TEXT NOT NULL,
                echeance TEXT NOT NULL,
                priorite TEXT NOT NULL
            )
            """.trimIndent()
        )
        db.execSQL(
            """
            CREATE TABLE taches_faites (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titre TEXT NOT NULL,
                echeance TEXT NOT NULL,
                date_fin TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS taches")
        db.execSQL("DROP TABLE IF EXISTS taches_faites")
        onCreate(db)
    }

    // ---------- Tâches ajoutées par l’utilisateur ----------

    fun ajouterTache(t: Tache): Long {
        val values = ContentValues().apply {
            put("titre", t.titre)
            put("echeance", t.echeance)
            put("priorite", t.priorite)
        }
        return writableDatabase.insert("taches", null, values)
    }

    fun listerTaches(): List<Tache> {
        val liste = mutableListOf<Tache>()
        val cursor = readableDatabase.rawQuery(
            "SELECT id, titre, echeance, priorite FROM taches ORDER BY echeance ASC", null
        )
        cursor.use {
            while (it.moveToNext()) {
                liste.add(
                    Tache(it.getString(1), it.getString(2), it.getString(3), it.getLong(0))
                )
            }
        }
        return liste
    }

    fun supprimerTache(id: Long) {
        writableDatabase.delete("taches", "id = ?", arrayOf(id.toString()))
    }

    // ---------- Tâches terminées ----------

    fun marquerTerminee(t: Tache): Long {
        val values = ContentValues().apply {
            put("titre", t.titre)
            put("echeance", t.echeance)
            put("date_fin", System.currentTimeMillis().toString())
        }
        return writableDatabase.insert("taches_faites", null, values)
    }

    fun listerTerminees(): List<String> {
        val result = mutableListOf<String>()
        val cursor = readableDatabase.rawQuery(
            "SELECT titre, echeance FROM taches_faites ORDER BY id DESC", null
        )
        cursor.use {
            while (it.moveToNext()) {
                result.add("${it.getString(0)}  (échéance ${it.getString(1)})")
            }
        }
        return result
    }

    fun toutEffacer() {
        writableDatabase.delete("taches_faites", null, null)
    }
}