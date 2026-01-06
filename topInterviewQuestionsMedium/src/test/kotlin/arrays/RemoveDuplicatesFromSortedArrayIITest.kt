package arrays

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class RemoveDuplicatesFromSortedArrayIITest {

    private val solution = RemoveDuplicatesFromSortedArrayII()

    @Test
    fun `example 1`() {
        val nums = intArrayOf(1, 1, 1, 2, 2, 3)
        val expectedNums = intArrayOf(1, 1, 2, 2, 3)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }

    @Test
    fun `example 2`() {
        val nums = intArrayOf(0, 0, 1, 1, 1, 1, 2, 3, 3)
        val expectedNums = intArrayOf(0, 0, 1, 1, 2, 3, 3)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }

    @Test
    fun `empty array`() {
        val nums = intArrayOf()
        val expectedNums = intArrayOf()
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
    }

    @Test
    fun `single element`() {
        val nums = intArrayOf(1)
        val expectedNums = intArrayOf(1)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }

    @Test
    fun `two same elements`() {
        val nums = intArrayOf(1, 1)
        val expectedNums = intArrayOf(1, 1)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }

    @Test
    fun `three same elements`() {
        val nums = intArrayOf(1, 1, 1)
        val expectedNums = intArrayOf(1, 1)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }

    @Test
    fun `all unique elements`() {
        val nums = intArrayOf(1, 2, 3, 4, 5)
        val expectedNums = intArrayOf(1, 2, 3, 4, 5)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }

    @Test
    fun `mixed duplicates`() {
        val nums = intArrayOf(1, 1, 1, 2, 2, 2, 3, 3)
        val expectedNums = intArrayOf(1, 1, 2, 2, 3, 3)
        val k = solution.removeDuplicates(nums)

        Assertions.assertEquals(expectedNums.size, k)
        for (i in 0 until k) {
            Assertions.assertEquals(expectedNums[i], nums[i])
        }
    }
}