package com.example.restauranttapp

import android.os.Bundle
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.restauranttapp.modelo.CuentaMesa
import com.example.restauranttapp.modelo.ItemMenu
import com.example.restauranttapp.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {


    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var swIncluirPropina: CompoundButton
    private lateinit var tvMontoComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvMontoTotal: TextView

    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var itemMesaPastel: ItemMesa
    private lateinit var itemMesaCazuela: ItemMesa

    private val formatoPesos: NumberFormat = NumberFormat.getNumberInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarVistas()
        inicializarModelo()
        configurarEventos()
        actualizarMontosEnPantalla()
    }


    private fun inicializarVistas() {
        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        swIncluirPropina = findViewById(R.id.swIncluirPropina)
        tvMontoComida = findViewById(R.id.tvMontoComida)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvMontoTotal = findViewById(R.id.tvMontoTotal)
    }


    private fun inicializarModelo() {

        val menuPastel = ItemMenu(nombre = "Pastel de Choclo", precio = "12000")
        val menuCazuela = ItemMenu(nombre = "Cazuela", precio = "10000")


        cuentaMesa = CuentaMesa(mesa = 1)


        itemMesaPastel = ItemMesa(itemMenu = menuPastel, cantidad = 0)
        itemMesaCazuela = ItemMesa(itemMenu = menuCazuela, cantidad = 0)

        cuentaMesa.agregarItem(itemMesaPastel)
        cuentaMesa.agregarItem(itemMesaCazuela)
    }


    private fun configurarEventos() {

        etCantidadPastel.doAfterTextChanged { texto ->
            val cantidad = texto?.toString()?.toIntOrNull() ?: 0
            itemMesaPastel.cantidad = cantidad
            actualizarMontosEnPantalla()
        }


        etCantidadCazuela.doAfterTextChanged { texto ->
            val cantidad = texto?.toString()?.toIntOrNull() ?: 0
            itemMesaCazuela.cantidad = cantidad
            actualizarMontosEnPantalla()
        }


        swIncluirPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarMontosEnPantalla()
        }
    }


    private fun actualizarMontosEnPantalla() {
        tvSubtotalPastel.text = formatearPesos(itemMesaPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatearPesos(itemMesaCazuela.calcularSubtotal())
        tvMontoComida.text = formatearPesos(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatearPesos(cuentaMesa.calcularPropina())
        tvMontoTotal.text = formatearPesos(cuentaMesa.calcularTotalConPropina())
    }


    private fun formatearPesos(monto: Int): String {
        return "$" + formatoPesos.format(monto)
    }
}