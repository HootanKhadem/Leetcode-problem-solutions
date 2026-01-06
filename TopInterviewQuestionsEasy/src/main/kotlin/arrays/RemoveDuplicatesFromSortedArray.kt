package dw.arrays

// this is my solution to the following link https://leetcode.com/explore/featured/card/top-interview-questions-easy/92/array/727/
fun removeDuplicates(nums: IntArray): Int {
    var returnValue = 1
    var unique = 0
    for (i in nums.indices) {
        if (nums[i] != nums[unique]) {
            nums[unique + 1] = nums[i]
            unique++
            returnValue++
        } else {
            continue
        }
    }
    return returnValue
}