package com.example.practical_18

import org.junit.Test
import org.junit.Assert.*
import org.mockito.Mockito.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun mockito_isWorking() {
        val mockedList = mock(List::class.java)
        `when`(mockedList.size).thenReturn(42)

        assertEquals(42, mockedList.size)
        verify(mockedList).size
    }
}