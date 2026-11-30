package com.example.practical_18

import org.junit.Test
import org.junit.Assert.*

class CalculatorTest {

    private val calculator = Calculator()

    @Test
    fun testAdd() {
        val result = calculator.add(2, 3)
        assertEquals(5, result)
    }
}
