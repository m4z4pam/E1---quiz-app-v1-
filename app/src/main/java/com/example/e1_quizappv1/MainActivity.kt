package com.example.e1_quizappv1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val questions = arrayOf(
        "¿El cielo es azul?",
        "¿2 + 2 = 4?",
        "¿El agua hierve a 50 grados?",
        "¿La Tierra es octagonal?",
        "¿El sol es una foca?",
        "¿Los pingüinos pueden volar?",
        "¿La capital de Francia es jordania?",
        "¿Un huevo tiene forma elíptica decadrecuagonal?",
        "¿Un triángulo tiene 99 lados?"
    )

    private val answers = arrayOf(
        true,
        true,
        false,
        false,
        true,
        false,
        true,
        true,
        false,
    )

    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnTrue: Button = findViewById(R.id.btnTrue)
        val btnFalse: Button = findViewById(R.id.btnFalse)
        val btnPrev: Button = findViewById(R.id.btnPrev)
        val btnNext: Button = findViewById(R.id.btnNext)

        val textPregunta: TextView = findViewById(R.id.pregunta)
        val textProgreso: TextView = findViewById(R.id.progreso)

        updateUI(textPregunta, textProgreso)

        btnTrue.setOnClickListener {
            if (answers[currentIndex]) {
                Toast.makeText(this, "Correcto", Toast.LENGTH_SHORT).show()
                nextQuestion(textPregunta, textProgreso)
            } else {
                Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show()
            }
        }

        btnFalse.setOnClickListener {
            if (!answers[currentIndex]) {
                Toast.makeText(this, "Correcto", Toast.LENGTH_SHORT).show()
                nextQuestion(textPregunta, textProgreso)
            } else {
                Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show()
            }
        }

        btnPrev.setOnClickListener {
            prevQuestion(textPregunta, textProgreso)
        }

        btnNext.setOnClickListener {
            nextQuestion(textPregunta, textProgreso)
        }
    }

    private fun updateUI(textPregunta: TextView, textProgreso: TextView) {
        textPregunta.text = questions[currentIndex]
        textProgreso.text = "Pregunta ${currentIndex + 1} de ${questions.size}"
    }

    private fun nextQuestion(textPregunta: TextView, textProgreso: TextView) {
        if (currentIndex < questions.size - 1) {
            currentIndex++
            updateUI(textPregunta, textProgreso)
        } else {
            Toast.makeText(this, "¡Quiz finalizado!", Toast.LENGTH_LONG).show()
        }
    }

    private fun prevQuestion(textPregunta: TextView, textProgreso: TextView) {
        if (currentIndex > 0) {
            currentIndex--
            updateUI(textPregunta, textProgreso)
        } else {
            Toast.makeText(this, "Ya estás en la primera pregunta", Toast.LENGTH_SHORT).show()
        }
    }
}
