package arrays

class RemoveDuplicatesFromSortedArrayII {
    fun removeDuplicates(nums: IntArray): Int {
        var returnValue = 1
        var unique = 0
        var repeatedUniqueElement = 1
        if (nums.isEmpty()) return 0
        if (nums.size == 1) return 1
        for (i in nums.indices) {
            if (i == 0) continue
            if (nums[i] == nums[unique] && repeatedUniqueElement < 2) {
                repeatedUniqueElement++
            }
            if (nums[i] == nums[unique] && repeatedUniqueElement >= 2) {
                unique = i
            }
            if (nums[i] != nums[unique]) {
                nums[unique] = nums[i]
                unique++
                returnValue++
                if (i + 1 < nums.size && nums[i] != nums[i + 1]) {
                    repeatedUniqueElement = 1
                    unique = i
                } else {
                    unique++
                    returnValue++
                }
            } else {
                continue
            }
        }
        if (unique == 0) returnValue++

        return returnValue
    }
}