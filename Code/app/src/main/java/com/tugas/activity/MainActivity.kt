package com.tugas.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "LifecycleApp"
    private lateinit var tvStatusLifecycle: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvStatusLifecycle = findViewById(R.id.tv_lifecycle_status)
        val btnPindahDetail = findViewById<Button>(R.id.btn_pindah_detail)

        btnPindahDetail.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            startActivity(intent)
        }

        tampilkanStatus("onCreate() dipanggil")
    }

    override fun onStart() {
        super.onStart()
        tampilkanStatus("onStart() dipanggil")
    }

    override fun onResume() {
        super.onResume()
        tampilkanStatus("onResume() dipanggil")
    }

    override fun onPause() {
        super.onPause()
        tampilkanStatus("onPause() dipanggil")
    }

    override fun onStop() {
        super.onStop()
        tampilkanStatus("onStop() dipanggil")
    }

    override fun onDestroy() {
        super.onDestroy()
        tampilkanStatus("onDestroy() dipanggil")
    }

    override fun onRestart() {
        super.onRestart()
        tampilkanStatus("onRestart() dipanggil")
    }

    private fun tampilkanStatus(status: String) {
        Log.d(TAG, status)
        Toast.makeText(this, status, Toast.LENGTH_SHORT).show()

        if (::tvStatusLifecycle.isInitialized) {
            tvStatusLifecycle.text = "Status Lifecycle: $status"
        }
    }
}