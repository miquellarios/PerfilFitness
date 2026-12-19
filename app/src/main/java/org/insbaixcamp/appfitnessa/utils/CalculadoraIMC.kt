package org.insbaixcamp.appfitnessa.utils

import kotlin.math.round

object CalculadoraIMC {
    /**
     * Calcula l'IMC amb el pes en kg i l'alçada en cm, arrodonit a dos decimals.
     * Retorna 0.0 si el pes és negatiu o no finit, o si l'alçada no és positiva.
     */
    fun calcularIMC(pes: Double, alçada: Int): Double {
        if (alçada <= 0 || pes < 0 || !pes.isFinite()) return 0.0

        val alturaMetres = alçada / 100.0
        val imc = pes / (alturaMetres * alturaMetres)
        return round(imc * 100) / 100
    }
}
