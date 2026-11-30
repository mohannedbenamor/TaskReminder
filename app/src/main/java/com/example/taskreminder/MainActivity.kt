package com.example.taskreminder

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d("LIFECYCLE", "MainActivity : onCreate")

        findViewById<Button>(R.id.btnTasks).setOnClickListener {
            Toast.makeText(this, "Bonjour !", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, TasksActivity::class.java))
        }
    }

    override fun onStart()   { super.onStart();   Log.d("LIFECYCLE", "MainActivity : onStart") }
    override fun onResume()  { super.onResume();  Log.d("LIFECYCLE", "MainActivity : onResume") }
    override fun onPause()   { super.onPause();   Log.d("LIFECYCLE", "MainActivity : onPause") }
    override fun onStop()    { super.onStop();    Log.d("LIFECYCLE", "MainActivity : onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("LIFECYCLE", "MainActivity : onDestroy") }
}