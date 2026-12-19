package org.insbaixcamp.appfitnessa

import org.insbaixcamp.appfitnessa.utils.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {
    @Test
    fun testCalcularIMC_ValorsStandard() {
        val pes = 70.0
        val alçada = 170
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaBaixa() {
        val pes = 70.0
        val alçada = 100
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(70.0, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaAlta() {
        val pes = 70.0
        val alçada = 250
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(11.2, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_PesVariat() {
        val imc1 = CalculadoraIMC.calcularIMC(60.0, 170)
        assertEquals(20.76, imc1, 0.01)

        val imc2 = CalculadoraIMC.calcularIMC(85.0, 180)
        assertEquals(26.23, imc2, 0.01)
    }

    @Test
    fun testCalcularIMC_PesZero() {
        val imc = CalculadoraIMC.calcularIMC(0.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida() {
        val imcZero = CalculadoraIMC.calcularIMC(70.0, 0)
        assertEquals(0.0, imcZero, 0.0)

        val imcNegatiu = CalculadoraIMC.calcularIMC(70.0, -170)
        assertEquals(0.0, imcNegatiu, 0.0)
    }

    @Test
    fun testCalcularIMC_PesNegatiu() {
        val imc = CalculadoraIMC.calcularIMC(-70.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun calcularIMC_pes80Alcada200_retorna20() {
        // Arrange
        val pes = 80.0
        val alçada = 200

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(20.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesDecimal72_5Alcada175_retorna23_67() {
        // Arrange
        val pes = 72.5
        val alçada = 175

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(23.67, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pes65Alcada173_arrodoneixA21_72() {
        // Arrange
        val pes = 65.0
        val alçada = 173

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(21.72, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pes1Alcada1_retorna10000() {
        // Arrange
        val pes = 1.0
        val alçada = 1

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(10000.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesIAlcadaZero_retornaZero() {
        // Arrange
        val pes = 0.0
        val alçada = 0

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesNegatiuProperAZero_retornaZero() {
        // Arrange
        val pes = -0.01
        val alçada = 180

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesNaN_retornaZero() {
        // Arrange
        val pes = Double.NaN
        val alçada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesInfinitPositiu_retornaZero() {
        // Arrange
        val pes = Double.POSITIVE_INFINITY
        val alçada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alçada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }
}
