package com.example.inventariopapeleria

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ReportesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reportes2)

        val btnInventario = findViewById<Button>(R.id.btnReporteInventario)
        val btnVentas = findViewById<Button>(R.id.btnReporteVentas)
        val btnVolver = findViewById<Button>(R.id.btnVolverMenu)

        btnInventario.setOnClickListener {
            // Aquí después puedes mostrar el reporte de inventario
        }

        btnVentas.setOnClickListener {
            // Aquí después puedes mostrar el reporte de ventas
        }

        btnVolver.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}