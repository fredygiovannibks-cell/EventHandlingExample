package com.example.eventhandlingexample

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
// Import otomatis untuk View Binding aplikasi kamu
import com.example.eventhandlingexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Deklarasi variabel binding sesuai modul
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Aksi ketika tombol btnDisplayMessage diklik
        binding.btnDisplayMessage.setOnClickListener {
            Toast.makeText(
                applicationContext,
                "Hello World",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}