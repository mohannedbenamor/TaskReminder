package com.example.taskreminder

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class TacheAdapter(context: Context, private val taches: List<Tache>) :
    ArrayAdapter<Tache>(context, R.layout.item_tache, taches) {

    @SuppressLint("SetTextI18n")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val ligne = convertView
            ?: View.inflate(context, R.layout.item_tache, null)

        val t = taches[position]
        ligne.findViewById<TextView>(R.id.tvTitre).text = t.titre
        ligne.findViewById<TextView>(R.id.tvEcheance).text = "Échéance : ${t.echeance}"

        val icone = when (t.priorite) {
            "haute"   -> android.R.drawable.ic_dialog_alert
            "moyenne" -> android.R.drawable.ic_menu_recent_history
            else      -> android.R.drawable.ic_menu_agenda
        }
        ligne.findViewById<ImageView>(R.id.imgPriorite).setImageResource(icone)
        return ligne
    }
}