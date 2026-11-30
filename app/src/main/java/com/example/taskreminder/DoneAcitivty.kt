package com.example.taskreminder

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast

class DoneActivity : Activity() {

    private lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_done)
        db = DBHelper(this)
        rafraichir()

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            db.toutEffacer()
            Toast.makeText(this, "Liste vidée", Toast.LENGTH_SHORT).show()
            rafraichir()
        }
    }

    private fun rafraichir() {
        val items = db.listerTerminees()
        findViewById<ListView>(R.id.listViewDone).adapter =
            ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        findViewById<TextView>(R.id.tvEmpty).visibility =
            if (items.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onDestroy() { db.close(); super.onDestroy() }
}