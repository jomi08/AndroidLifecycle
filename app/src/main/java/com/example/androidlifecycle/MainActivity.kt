package com.example.androidlifecycle

import android.content.Intent
import android.nfc.Tag
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val TAG="JOMI"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "MainActivityOnCreate")
        setContentView(R.layout.activity_main)
        val btnNext = findViewById<Button>(R.id.btn_next)
        btnNext.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "MainActivityOnStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "MainActivityOnResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "MainActivityOnPause")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "MainActivityOnRestart")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "MainActivityOnStop")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MainActivityOnDestroy")
    }
}
