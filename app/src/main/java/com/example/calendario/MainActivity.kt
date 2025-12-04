package com.example.calendario

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    // Declaramos las variables para los Views fuera del onCreate
    // para poder acceder a ellas desde cualquier parte de la clase.
    private lateinit var tvFecha: TextView
    private lateinit var btnSeleccionar: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Esto conecta el layout XML con esta clase

        // Inicializamos las variables con sus respectivos IDs del archivo XML.
        tvFecha = findViewById(R.id.tv_fecha)
        btnSeleccionar = findViewById(R.id.btn_seleccionar)

        // Configuramos el listener para el clic del botón.
        // El código dentro de las llaves {} se ejecutará cuando el usuario presione el botón.
        btnSeleccionar.setOnClickListener {
            showDatePickerDialog()
        }
    }

    private fun showDatePickerDialog() {
        // Obtenemos la fecha actual para mostrarla por defecto en el DatePicker.
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        // Creamos el DatePickerDialog.
        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                // Esta parte se ejecuta cuando el usuario selecciona una fecha y presiona "OK".
                // OJO: Los meses se cuentan desde 0 (enero=0, febrero=1, etc.), por eso sumamos 1.
                val fechaSeleccionada = "$selectedDay/${selectedMonth + 1}/$selectedYear"

                // Actualizamos el texto del TextView.
                tvFecha.text = fechaSeleccionada
            },
            year,
            month,
            day
        )

        // Mostramos el diálogo.
        datePickerDialog.show()
    }
}
