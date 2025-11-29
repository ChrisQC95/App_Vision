package com.example.mykhuella

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mykhuella.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura el listener para el botón "INGRESAR"
        binding.btnIngresar.setOnClickListener {
            // Navega a MainActivity (la pantalla de los botones y la IA)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            // Opcional: Finaliza esta actividad para que el usuario no pueda volver con "back"
            finish()
        }
    }
}