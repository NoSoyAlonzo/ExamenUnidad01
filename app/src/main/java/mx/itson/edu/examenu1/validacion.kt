package mx.itson.edu.examenu1

import android.content.Context
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class validacion(private val context: AppCompatActivity) {


    fun validar_entrada(editText: EditText):Double?{
        val texto=editText.text.toString()

        if(texto.isEmpty()){

            mostrarError("campo vacio favor de ingresar valor")
            return null
        }
        return try {
            texto.toDouble()
        }catch (e: NumberFormatException){
            mostrarError("ingresar numero valido")
            null
        }
    }

    fun mostrarError(mensaje:String){

        Toast.makeText(context,mensaje, Toast.LENGTH_SHORT).show()
    }
}