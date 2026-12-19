package org.insbaixcamp.appfitnessa.utils

import kotlin.math.round

object CalculadoraIMC {
    /** Calcula l'IMC a partir del pes en kg i l'alçada en cm, arrodonit a dues xifres decimals. */
    fun calcularIMC(pes: Double, alçada: Int): Double {
        if (alçada <= 0 || pes < 0) return 0.0

        val alturaMetres = alçada / 100.0
        val imc = pes / (alturaMetres * alturaMetres)
        return round(imc * 100) / 100
    }
}
