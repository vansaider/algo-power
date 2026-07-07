package algo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
public class TwoSum {

  public static void main(String[] args) {
    int[] nums = new int[] {0,4,3,0};
    int target = 0;
    Arrays.stream(twoSum(nums, target)).forEach(System.out::println);
    Arrays.stream(twoSumOnMap(nums, target)).forEach(System.out::println);
  }

  public static int[] twoSum(int[] nums, int target) {
    int left = 0;
    int rightEnd = nums.length - 1;
    int right = rightEnd;
    int[] resultNums = null;
    while (left < rightEnd) {
      int resultSum = nums[left] + nums[right];
      if (resultSum == target) {
        resultNums = new int[] {left, right};
        break;
      }
      if (left + 1 == right) {
        left++;
        right = rightEnd;
      } else {
        right--;
      }
    }
    return resultNums;
  }

  public static int[] twoSumOnMap(int[] nums, int target) {
    Map<Integer, Integer> indexesByValues = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      int currentValue = nums[i];
      int desiredValue = target - currentValue;
      if (indexesByValues.containsKey(desiredValue)) {
        return new int[] {indexesByValues.get(desiredValue), i};
      } else {
        indexesByValues.put(currentValue, i);
      }
    }
    return null;
  }

  /**
   * Дан массив целых чисел nums и целое число target.
   * Вернуть два числа (не индексы), которые в сумме дают target.
   * Гарантируется, что решение существует и единственное. Порядок не важен.
   *
   * @param nums [3, 2, 4]
   * @param target 6
   * @return [2, 4]  (или [4, 2])
   */
  public static int[] valuesTwoSum(int[] nums, int target) {
    Arrays.sort(nums);
    int left = 0;
    int right = nums.length - 1;
    while (left < right) {
      int leftValue = nums[left];
      int rightValue = nums[right];
      if (leftValue + rightValue == target) {
        return new int[] {leftValue, rightValue};
      }

      int sum = leftValue + rightValue;
      if (sum < target) {
        left++;
      } else {
        right--;
      }
    }
    return null;
  }

  public static int[] valuesTwoSumOnMap(int[] nums, int target) {
    HashMap<Integer, Integer> indexesByValues = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      int needed = target - nums[i];
      if (indexesByValues.containsKey(needed)) {
        return new int[] {indexesByValues.get(needed), i};
      } else {
        indexesByValues.put(nums[i], i);
      }
    }
    return null;
  }

}