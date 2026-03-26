package mx.itson.edu.examenu1

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    ///
    private lateinit var spinnerOrigen: Spinner
    private lateinit var inputValor: EditText
    private lateinit var btnCelsius: Button
    private lateinit var btnFahrenheit: Button
    private lateinit var btnKelvin: Button
    private lateinit var resultadoValor: TextView
    private lateinit var txtAdvertencia: TextView
    ///
    private lateinit var converter: conversion_grados
    private lateinit var validator: validacion
    //variable Unidad de conversion
    private var unidadOrigen = conversion_grados.Unidad.CELSIUS

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        inicializarHelpers()
        inicializarVistas()
        configurarSpinner()
        configurarBotones()

    }

    private fun inicializarHelpers() {
        converter = conversion_grados()
        validator = validacion(this)
    }

    private fun inicializarVistas() {
        spinnerOrigen = findViewById(R.id.spinner_origen)
        inputValor = findViewById(R.id.input_valor)
        btnCelsius = findViewById(R.id.btn_celsius)
        btnFahrenheit = findViewById(R.id.btn_fahrenheit)
        btnKelvin = findViewById(R.id.btn_kelvin)
        resultadoValor = findViewById(R.id.resultado_valor)
        txtAdvertencia = findViewById(R.id.txt_advertencia)
    }

    private fun configurarSpinner() {
        val unidades = arrayOf("Celsius", "Fahrenheit", "Kelvin")
        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, unidades)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerOrigen.adapter = adaptador

        spinnerOrigen.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                unidadOrigen = when (position) {
                    0 -> conversion_grados.Unidad.CELSIUS
                    1 -> conversion_grados.Unidad.FAHRENHEIT
                    else -> conversion_grados.Unidad.KELVIN
                }
                limpiarResultado()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                unidadOrigen = conversion_grados.Unidad.CELSIUS
            }
        }
    }

    private fun configurarBotones() {
        btnCelsius.setOnClickListener { realizarConversion(conversion_grados.Unidad.CELSIUS) }
        btnFahrenheit.setOnClickListener { realizarConversion(conversion_grados.Unidad.FAHRENHEIT) }
        btnKelvin.setOnClickListener { realizarConversion(conversion_grados.Unidad.KELVIN) }
    }
    private fun realizarConversion(unidadDestino: conversion_grados.Unidad) {
        // Validar entrada
        val valor = validator.validar_entrada(inputValor)
        if (valor == null) return

        // Realizar conversión usando la clase separada
        val resultado = converter.convertir(valor, unidadOrigen, unidadDestino)

        // Mostrar resultado
        if (resultado.Rexitoso) {
            mostrarResultado(resultado)
        } else {
            validator.mostrarError(resultado.mensaje ?: "Error en la conversión")
        }
    }

    private fun mostrarResultado(resultado: conversion_grados.Resultado_conversion) {
        // Mostrar valor formateado
        val textoFormateado = converter.formatearResultado(resultado.valor, resultado.unidad)
        resultadoValor.text = textoFormateado

        if (resultado.mensaje != null) {
            mostrarAdvertencia(resultado.mensaje, false)
        } else {
            ocultarAdvertencia()
        }
    }

    private fun limpiarResultado() {
        resultadoValor.text = "---"
        ocultarAdvertencia()
    }
    private fun mostrarAdvertencia(mensaje: String, esError: Boolean = true) {
        txtAdvertencia.text = mensaje
        txtAdvertencia.visibility = android.view.View.VISIBLE

        if (esError) {
            txtAdvertencia.setTextColor(resources.getColor(android.R.color.holo_red_dark))
        } else {
            txtAdvertencia.setTextColor(resources.getColor(android.R.color.holo_green_dark))
        }

        // Ocultar después de 3 segundos
        txtAdvertencia.postDelayed({
            ocultarAdvertencia()
        }, 3000)
    }


    private fun ocultarAdvertencia() {
        txtAdvertencia.visibility = android.view.View.GONE
    }

}