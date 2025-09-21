package com.miempresa.usocontrolesv1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.round

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnCalcular.setOnClickListener {

            val t1 = getNota(R.id.t1)
            val t2 = getNota(R.id.t2)
            val t3 = getNota(R.id.t3)
            val t4 = getNota(R.id.t4)


            val l1 = getNota(R.id.l1); val l2 = getNota(R.id.l2)
            val l3 = getNota(R.id.l3); val l4 = getNota(R.id.l4)
            val l5 = getNota(R.id.l5); val l6 = getNota(R.id.l6)
            val l7 = getNota(R.id.l7); val l8 = getNota(R.id.l8)


            val susti = getNota(R.id.edtSusti)


            if (listOf(t1,t2,t3,t4,l1,l2,l3,l4,l5,l6,l7,l8).any { it == null }) {
                Toast.makeText(this, "Faltan notas o están fuera de rango (0-20)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val promTeoria = listOf(t1!!,t2!!,t3!!,t4!!).sortedDescending().take(3).average()


            val promLab = listOf(l1!!,l2!!,l3!!,l4!!,l5!!,l6!!,l7!!,l8!!).average()


            var final = promTeoria * 0.3 + promLab * 0.7


            if (final < 10.5 && susti != null) {
                val todas = listOf(t1,t2,t3,t4,l1,l2,l3,l4,l5,l6,l7,l8).map { it!! }.toMutableList()
                val minNota = todas.minOrNull()!!
                todas[todas.indexOf(minNota)] = susti
                val nuevasTeorias = todas.take(4).sortedDescending().take(3).average()
                val nuevasLabs = todas.drop(4).average()
                final = nuevasTeorias * 0.3 + nuevasLabs * 0.7
            }

            val red = round(final * 100) / 100
            val estado = if (red >= 10.5) "APROBADO" else "DESAPROBADO"

            txtResultado.text = "Promedio Final: $red\nEstado: $estado"
        }
    }

    private fun getNota(id: Int): Double? {
        val txt = findViewById<EditText>(id).text.toString()
        val n = txt.toDoubleOrNull() ?: return null
        return if (n in 0.0..20.0) n else null
    }
}
