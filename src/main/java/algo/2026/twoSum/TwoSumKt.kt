package algo.`2026`.twoSum


/**
 * Given an array of integers nums and an integer target,
 * return indices of the two numbers such that they add up to target.
 * You may assume that each input would have exactly one solution,
 * and you may not use the same element twice.
 * You can return the answer in any order
 *
 * Example 1:
 *
 * Input: nums = [2,7,11,15], target = 9
 * Output: [0,1]
 * Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
 */
fun main() {
    val nums: Array<Int> = arrayOf( 2, 7, 11, 15 )
    val target = 9
    println(twoSum(nums, target).contentToString())
}

fun twoSum(intArray: Array<Int>, target: Int): Array<Int?> {
    var left = 0
    val rightEnd = intArray.size - 1
    var right = rightEnd
    val resultIndexesArray = arrayOfNulls<Int>(2)
    while (left < rightEnd) {
        val checkSum = intArray[left] + intArray[right]
        if (checkSum == target) {
            resultIndexesArray[0] = left
            resultIndexesArray[1] = right
            return resultIndexesArray
        }
        if (left +1 == right) {
            left++
            right = rightEnd
        } else {
            right--
        }
    }
    return resultIndexesArray
}