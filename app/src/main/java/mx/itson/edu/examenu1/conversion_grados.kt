package mx.itson.edu.examenu1

import android.R

class conversion_grados {

    companion object {
        private const val celsius_farenheitFact = 9.0 / 5.0
        private const val farenheit_celsiusFact = 5.0 / 9.0
        private const val kelvinFact = 273.15
    }

    enum class Unidad(val simbolo: String, val nombre: String) {

        CELSIUS("°C", "Celsius"),
        FAHRENHEIT("°F", "Fahrenheit"),
        KELVIN("K", "Kelvin")
    }

    data class Resultado_conversion(

        val valor: Double,
        val unidad: Unidad,
        val Rexitoso: Boolean,
        val mensaje: String? = null
    )

    fun convertir(valor: Double, origen: Unidad, destino: Unidad): Resultado_conversion {

        if (origen == destino) {
            return Resultado_conversion(
                valor = valor,
                unidad = destino,
                Rexitoso = true,
                mensaje = "Unidad y destino son iguales , no cambia nada"
            )
        }
        try {
            val celsius = when (origen) {
                Unidad.CELSIUS -> valor
                Unidad.FAHRENHEIT -> convertirFahrenheitACelsius(valor)
                Unidad.KELVIN -> convertirKelvinACelsius(valor)
            }
            val resultado = when (destino) {
                Unidad.CELSIUS -> celsius
                Unidad.FAHRENHEIT -> convertirCelsiusAFahrenheit(celsius)
                Unidad.KELVIN -> convertirCelsiusAKelvin(celsius)
            }
            return Resultado_conversion(
                valor = resultado,
                unidad = destino,
                Rexitoso = true,
                mensaje = null
            )
        } catch (e: Exception) {
            return Resultado_conversion(
                valor = 0.0,
                unidad = destino,
                Rexitoso = false,
                mensaje = "Error en la conversión: ${e.message}"
            )
        }
    }
    fun convertirCelsiusAFahrenheit(celsius: Double): Double{
        return (celsius * celsius_farenheitFact) + 32
    }
    fun convertirFahrenheitACelsius(fahrenheit: Double): Double{
        return (fahrenheit - 32) * farenheit_celsiusFact
    }

    fun  convertirCelsiusAKelvin (celsius: Double): Double{
        return celsius + kelvinFact
    }

    fun convertirKelvinACelsius(kelvin: Double): Double{
        return kelvin - kelvinFact
    }
    fun convertirFahrenheitAKelvin(fahrenheit: Double): Double{
        val celsius = convertirFahrenheitACelsius(fahrenheit)
        return convertirCelsiusAKelvin(celsius)
    }

    fun convertirKelvinAFahrenheit(kelvin: Double): Double{
        val celsius = convertirKelvinACelsius(kelvin)
        return convertirCelsiusAFahrenheit(celsius)
    }

    fun formatearResultado(valor: Double, unidad: Unidad, decimales: Int = 2): String{
        return String.format("%.${decimales}f ${unidad.simbolo}", valor)
    }


}
