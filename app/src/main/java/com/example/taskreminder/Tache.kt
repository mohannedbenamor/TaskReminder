package com.example.taskreminder

data class Tache(
    val titre: String,
    val echeance: String,   // "AAAA-MM-JJ"
    val priorite: String,   // "haute", "moyenne", "basse"
    val id: Long? = null    // null = tâche du JSON, sinon id SQLite
)