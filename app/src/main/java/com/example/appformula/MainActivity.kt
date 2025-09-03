package com.example.appformula

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Inserir Valores
        val edtTensao = findViewById<EditText>(R.id.edt_tensao)
        val edtCorrent = findViewById<EditText>(R.id.edt_corrent)
        val edtResist = findViewById<EditText>(R.id.edt_resist)

        //Botões
        val btnCalcular = findViewById<Button>(R.id.bnt_calc)
        val btnRestart = findViewById<Button>(R.id.bnt_rest)

        btnCalcular.setOnClickListener {
            //Converte de string para Double
            val textTensao = edtTensao.text.toString()
            val numT: Double? = textTensao.replace(",", ".").toDoubleOrNull()
            val textCorrent = edtCorrent.text.toString()
            val numC: Double? = textCorrent.replace(",", ".").toDoubleOrNull()
            val textResist = edtResist.text.toString()
            val numR: Double? = textResist.replace(",", ".").toDoubleOrNull()

            //Saber Resistência
            if (numT != null && numC != null && numR == null){
                val r = numT / numC
                mostrarResultado("Resistência", "R = $r Ω")
            }
            //Saber Corrente
            else if (numT != null && numR != null && numC == null){
                val c = numT / numR
                mostrarResultado("Corrente", "C = $c A")
            }
            //Saber Tensão
            else if (numC != null && numR != null && numT == null){
                val v = numC * numR
                mostrarResultado("Tensão", "V = $v V")
            } else{
                mostrarResultado("Erro", "Preencha exatamente 2 valores para calcular o terceiro.")
            }

        }

        //Limpar Valores
        btnRestart.setOnClickListener {
            edtTensao.text.clear()
            edtCorrent.text.clear()
            edtResist.text.clear()
        }
    }
    fun mostrarResultado(title: String, message: String){
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}