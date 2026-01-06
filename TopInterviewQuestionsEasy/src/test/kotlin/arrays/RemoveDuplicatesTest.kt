package arrays

import dw.arrays.removeDuplicates
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class RemoveDuplicatesTest {

    @Test
    fun testRemoveDuplicates() {
        val input = intArrayOf(1, 1, 2, 2, 3, 4, 4)
        val expected = intArrayOf(1, 2, 3, 4)
        val result = removeDuplicates(input)
        Assertions.assertArrayEquals(expected, input.sliceArray(0..<result))
        Assertions.assertEquals(4, result)
    }

    @Test
    fun testRemoveDuplicates2() {
        val input = intArrayOf(1,1,2)
        val expected = intArrayOf(1,2)
        val result = removeDuplicates(input)
        Assertions.assertArrayEquals(expected, input.sliceArray(0..<result))
        Assertions.assertEquals(2, result)
    }

}