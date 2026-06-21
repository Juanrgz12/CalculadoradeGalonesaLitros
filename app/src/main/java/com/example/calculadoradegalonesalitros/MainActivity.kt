package com.example.calculadoradegalonesalitros

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a los elementos del layout (XML)
        val etLitros = findViewById<EditText>(R.id.etLitros)
        val etPrecio = findViewById<EditText>(R.id.etPrecio)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvGalones = findViewById<TextView>(R.id.tvGalones)
        val tvGanancia = findViewById<TextView>(R.id.tvGanancia)

        // Constante de conversión de la fórmula
        val litrosPorGalon = 3.785

        btnCalcular.setOnClickListener {
            // Obtenemos el texto ingresado
            val litrosStr = etLitros.text.toString()
            val precioStr = etPrecio.text.toString()

            // Validamos que los campos no estén vacíos
            if (litrosStr.isNotEmpty() && precioStr.isNotEmpty()) {

                // L: Cantidad de litros (Entero)
                val L = litrosStr.toInt()

                // PG: Precio del galón (Real)
                val PG = precioStr.toDouble()

                // TG: Cantidad de galones que produce (Real)
                val TG = L / litrosPorGalon

                // GA: Ganancia por la entrega de leche (Real)
                val GA = TG * PG

                // Mostramos los resultados limitando a 2 decimales para que se vea limpio
                tvGalones.text = "Galones producidos (TG): %.2f".format(TG)
                tvGanancia.text = "Ganancia total (GA): $%.2f".format(GA)

            } else {
                // Mensaje de error si falta algún dato
                Toast.makeText(this, "Por favor, ingresa los litros y el precio", Toast.LENGTH_SHORT).show()
            }
        }
    }
}