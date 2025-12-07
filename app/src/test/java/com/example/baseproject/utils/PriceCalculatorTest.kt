package com.example.baseproject.utils

import com.example.baseproject.model.StorePrice
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.doubles.shouldBeGreaterThan
import io.kotest.matchers.doubles.shouldBeLessThan
import io.kotest.matchers.collections.shouldHaveSize

class PriceCalculatorTest : StringSpec({

    "parsePrecio debe convertir precio simple correctamente" {
        val resultado = PriceCalculator.parsePrecio("10000")
        resultado shouldBe 10000.0
    }

    "parsePrecio debe convertir precio con símbolo de dólar" {
        val resultado = PriceCalculator.parsePrecio("$15000")
        resultado shouldBe 15000.0
    }

    "parsePrecio debe convertir precio con puntos de miles" {
        val resultado = PriceCalculator.parsePrecio("25.000")
        resultado shouldBe 25000.0
    }

    "parsePrecio debe convertir precio con decimales" {
        val resultado = PriceCalculator.parsePrecio("15990,50")
        resultado shouldBe 15990.5
    }

    "parsePrecio debe manejar precio con $ y puntos" {
        val resultado = PriceCalculator.parsePrecio("$25.990")
        resultado shouldBe 25990.0
    }

    "parsePrecio debe retornar null para texto inválido" {
        val resultado = PriceCalculator.parsePrecio("abc")
        resultado shouldBe null
    }

    "parsePrecio debe retornar null para string vacío" {
        val resultado = PriceCalculator.parsePrecio("")
        resultado shouldBe null
    }

    "parsePrecio debe manejar espacios" {
        val resultado = PriceCalculator.parsePrecio("  10000  ")
        resultado shouldBe 10000.0
    }

    "formatPrecio debe formatear precio simple" {
        val resultado = PriceCalculator.formatPrecio(10000.0)
        resultado shouldBe "$10.000"
    }

    "formatPrecio debe formatear precio con miles" {
        val resultado = PriceCalculator.formatPrecio(125000.0)
        resultado shouldBe "$125.000"
    }

    "formatPrecio debe formatear precio con millones" {
        val resultado = PriceCalculator.formatPrecio(1500000.0)
        resultado shouldBe "$1.500.000"
    }

    "formatPrecio debe formatear cero" {
        val resultado = PriceCalculator.formatPrecio(0.0)
        resultado shouldBe "$0"
    }

    "encontrarPrecioMinimo debe encontrar el precio más bajo" {
        val precios = listOf(
            StorePrice(precio = "15000"),
            StorePrice(precio = "10000"),
            StorePrice(precio = "20000")
        )
        val minimo = PriceCalculator.encontrarPrecioMinimo(precios)
        minimo?.precio shouldBe "10000"
    }

    "encontrarPrecioMinimo debe retornar null para lista vacía" {
        val resultado = PriceCalculator.encontrarPrecioMinimo(emptyList())
        resultado shouldBe null
    }

    "encontrarPrecioMinimo debe manejar un solo precio" {
        val precios = listOf(StorePrice(precio = "10000"))
        val minimo = PriceCalculator.encontrarPrecioMinimo(precios)
        minimo?.precio shouldBe "10000"
    }

    "encontrarPrecioMinimo debe ignorar precios inválidos" {
        val precios = listOf(
            StorePrice(precio = "abc"),
            StorePrice(precio = "10000"),
            StorePrice(precio = "xyz")
        )
        val minimo = PriceCalculator.encontrarPrecioMinimo(precios)
        minimo?.precio shouldBe "10000"
    }

    "encontrarPrecioMaximo debe encontrar el precio más alto" {
        val precios = listOf(
            StorePrice(precio = "15000"),
            StorePrice(precio = "30000"),
            StorePrice(precio = "20000")
        )
        val maximo = PriceCalculator.encontrarPrecioMaximo(precios)
        maximo?.precio shouldBe "30000"
    }

    "encontrarPrecioMaximo debe retornar null para lista vacía" {
        val resultado = PriceCalculator.encontrarPrecioMaximo(emptyList())
        resultado shouldBe null
    }

    "encontrarPrecioMaximo debe manejar un solo precio" {
        val precios = listOf(StorePrice(precio = "25000"))
        val maximo = PriceCalculator.encontrarPrecioMaximo(precios)
        maximo?.precio shouldBe "25000"
    }

    "calcularPrecioPromedio debe calcular promedio correcto" {
        val precios = listOf(
            StorePrice(precio = "10000"),
            StorePrice(precio = "20000"),
            StorePrice(precio = "30000")
        )
        val promedio = PriceCalculator.calcularPrecioPromedio(precios)
        promedio shouldBe 20000.0
    }

    "calcularPrecioPromedio debe retornar null para lista vacía" {
        val resultado = PriceCalculator.calcularPrecioPromedio(emptyList())
        resultado shouldBe null
    }

    "calcularPrecioPromedio debe manejar un solo precio" {
        val precios = listOf(StorePrice(precio = "15000"))
        val promedio = PriceCalculator.calcularPrecioPromedio(precios)
        promedio shouldBe 15000.0
    }

    "calcularPrecioPromedio debe ignorar precios inválidos" {
        val precios = listOf(
            StorePrice(precio = "10000"),
            StorePrice(precio = "abc"),
            StorePrice(precio = "20000")
        )
        val promedio = PriceCalculator.calcularPrecioPromedio(precios)
        promedio shouldBe 15000.0
    }

    "calcularAhorro debe calcular diferencia entre máximo y mínimo" {
        val precios = listOf(
            StorePrice(precio = "10000"),
            StorePrice(precio = "15000"),
            StorePrice(precio = "20000")
        )
        val ahorro = PriceCalculator.calcularAhorro(precios)
        ahorro shouldBe 10000.0
    }

    "calcularAhorro debe retornar null para lista vacía" {
        val resultado = PriceCalculator.calcularAhorro(emptyList())
        resultado shouldBe null
    }

    "calcularAhorro debe retornar 0 para precios iguales" {
        val precios = listOf(
            StorePrice(precio = "10000"),
            StorePrice(precio = "10000")
        )
        val ahorro = PriceCalculator.calcularAhorro(precios)
        ahorro shouldBe 0.0
    }

    "calcularPorcentajeAhorro debe calcular 50% correctamente" {
        val resultado = PriceCalculator.calcularPorcentajeAhorro(10000.0, 5000.0)
        resultado shouldBe 50.0
    }

    "calcularPorcentajeAhorro debe calcular 25% correctamente" {
        val resultado = PriceCalculator.calcularPorcentajeAhorro(20000.0, 15000.0)
        resultado shouldBe 25.0
    }

    "calcularPorcentajeAhorro debe retornar 0 si precio original es 0" {
        val resultado = PriceCalculator.calcularPorcentajeAhorro(0.0, 5000.0)
        resultado shouldBe 0.0
    }

    "calcularPorcentajeAhorro debe retornar 0 si precio original es negativo" {
        val resultado = PriceCalculator.calcularPorcentajeAhorro(-1000.0, 500.0)
        resultado shouldBe 0.0
    }

    "calcularPorcentajeAhorro debe calcular 100% si descuento es gratis" {
        val resultado = PriceCalculator.calcularPorcentajeAhorro(10000.0, 0.0)
        resultado shouldBe 100.0
    }

    "aplicarDescuento debe aplicar 10% correctamente" {
        val resultado = PriceCalculator.aplicarDescuento(10000.0, 10.0)
        resultado shouldBe 9000.0
    }

    "aplicarDescuento debe aplicar 50% correctamente" {
        val resultado = PriceCalculator.aplicarDescuento(20000.0, 50.0)
        resultado shouldBe 10000.0
    }

    "aplicarDescuento debe aplicar 100% correctamente" {
        val resultado = PriceCalculator.aplicarDescuento(15000.0, 100.0)
        resultado shouldBe 0.0
    }

    "aplicarDescuento no debe aplicar descuento negativo" {
        val resultado = PriceCalculator.aplicarDescuento(10000.0, -10.0)
        resultado shouldBe 10000.0
    }

    "aplicarDescuento no debe aplicar descuento mayor a 100%" {
        val resultado = PriceCalculator.aplicarDescuento(10000.0, 150.0)
        resultado shouldBe 10000.0
    }

    "aplicarDescuento con 0% debe retornar precio original" {
        val resultado = PriceCalculator.aplicarDescuento(10000.0, 0.0)
        resultado shouldBe 10000.0
    }

    "calcularPrecioConIVA debe aplicar IVA 19% por defecto" {
        val resultado = PriceCalculator.calcularPrecioConIVA(10000.0)
        resultado shouldBe 11900.0
    }

    "calcularPrecioConIVA debe aplicar IVA personalizado" {
        val resultado = PriceCalculator.calcularPrecioConIVA(10000.0, 21.0)
        resultado shouldBe 12100.0
    }

    "calcularPrecioConIVA debe manejar precio 0" {
        val resultado = PriceCalculator.calcularPrecioConIVA(0.0)
        resultado shouldBe 0.0
    }

    "calcularPrecioConIVA no debe aplicar IVA negativo" {
        val resultado = PriceCalculator.calcularPrecioConIVA(10000.0, -10.0)
        resultado shouldBe 10000.0
    }

    "calcularPrecioConIVA no debe aplicar sobre precio negativo" {
        val resultado = PriceCalculator.calcularPrecioConIVA(-1000.0, 19.0)
        resultado shouldBe -1000.0
    }

    "ordenarPorPrecioAscendente debe ordenar de menor a mayor" {
        val precios = listOf(
            StorePrice(precio = "20000"),
            StorePrice(precio = "10000"),
            StorePrice(precio = "15000")
        )
        val ordenados = PriceCalculator.ordenarPorPrecioAscendente(precios)
        PriceCalculator.parsePrecio(ordenados[0].precio) shouldBe 10000.0
        PriceCalculator.parsePrecio(ordenados[2].precio) shouldBe 20000.0
    }

    "ordenarPorPrecioAscendente debe manejar lista vacía" {
        val ordenados = PriceCalculator.ordenarPorPrecioAscendente(emptyList())
        ordenados shouldHaveSize 0
    }

    // ============ TESTS DE ordenarPorPrecioDescendente ============

    "ordenarPorPrecioDescendente debe ordenar de mayor a menor" {
        val precios = listOf(
            StorePrice(precio = "10000"),
            StorePrice(precio = "30000"),
            StorePrice(precio = "20000")
        )
        val ordenados = PriceCalculator.ordenarPorPrecioDescendente(precios)
        PriceCalculator.parsePrecio(ordenados[0].precio) shouldBe 30000.0
        PriceCalculator.parsePrecio(ordenados[2].precio) shouldBe 10000.0
    }


    "filtrarPorRango debe filtrar precios en rango" {
        val precios = listOf(
            StorePrice(precio = "5000"),
            StorePrice(precio = "15000"),
            StorePrice(precio = "25000")
        )
        val filtrados = PriceCalculator.filtrarPorRango(precios, 10000.0, 20000.0)
        filtrados shouldHaveSize 1
        filtrados[0].precio shouldBe "15000"
    }

    "filtrarPorRango debe incluir límites del rango" {
        val precios = listOf(
            StorePrice(precio = "10000"),
            StorePrice(precio = "20000")
        )
        val filtrados = PriceCalculator.filtrarPorRango(precios, 10000.0, 20000.0)
        filtrados shouldHaveSize 2
    }

    "filtrarPorRango debe retornar lista vacía si no hay coincidencias" {
        val precios = listOf(
            StorePrice(precio = "5000"),
            StorePrice(precio = "30000")
        )
        val filtrados = PriceCalculator.filtrarPorRango(precios, 10000.0, 20000.0)
        filtrados shouldHaveSize 0
    }

    "compararPrecios debe retornar diferencia positiva" {
        val resultado = PriceCalculator.compararPrecios("15000", "10000")
        resultado shouldBe 5000.0
    }

    "compararPrecios debe retornar diferencia negativa" {
        val resultado = PriceCalculator.compararPrecios("10000", "15000")
        resultado shouldBe -5000.0
    }

    "compararPrecios debe retornar 0 para precios iguales" {
        val resultado = PriceCalculator.compararPrecios("10000", "10000")
        resultado shouldBe 0.0
    }

    "compararPrecios debe retornar null si algún precio es inválido" {
        val resultado = PriceCalculator.compararPrecios("abc", "10000")
        resultado shouldBe null
    }

    "calcularAhorroPorCantidad debe calcular precio total sin descuento" {
        val resultado = PriceCalculator.calcularAhorroPorCantidad(1000.0, 5, 0.0)
        resultado shouldBe 5000.0
    }

    "calcularAhorroPorCantidad debe aplicar descuento por volumen" {
        val resultado = PriceCalculator.calcularAhorroPorCantidad(1000.0, 10, 10.0)
        resultado shouldBe 9000.0
    }

    "estaDentroDelPresupuesto debe retornar true si precio es menor" {
        val resultado = PriceCalculator.estaDentroDelPresupuesto("10000", 15000.0)
        resultado shouldBe true
    }

    "estaDentroDelPresupuesto debe retornar true si precio es igual" {
        val resultado = PriceCalculator.estaDentroDelPresupuesto("10000", 10000.0)
        resultado shouldBe true
    }

    "estaDentroDelPresupuesto debe retornar false si precio es mayor" {
        val resultado = PriceCalculator.estaDentroDelPresupuesto("20000", 15000.0)
        resultado shouldBe false
    }

    "estaDentroDelPresupuesto debe retornar false si precio es inválido" {
        val resultado = PriceCalculator.estaDentroDelPresupuesto("abc", 10000.0)
        resultado shouldBe false
    }
})