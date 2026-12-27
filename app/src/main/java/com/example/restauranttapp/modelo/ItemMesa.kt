package com.example.restauranttapp.modelo

class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        val precioUnitario = itemMenu.precio.toIntOrNull() ?: 0
        return precioUnitario * cantidad
    }
}