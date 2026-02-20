package arrays_strings;

import java.util.HashMap;

public class TwoSum {
  public int[] twoSum(int[] nums, int target) {
    HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      int complement = target - nums[i];
      if (map.containsKey(complement)) {
        return new int[]{map.get(complement), i};
      }

      map.put(nums[i], i);
    }
    return new int[]{};
  }

  public static void main(String[] args) {
    TwoSum ts = new TwoSum();

    int[] result1 = ts.twoSum(new int[]{2, 7, 11, 15}, 9);
    System.out.println(result1[0] + ", " + result1[1]); // expected: 0, 1

    int[] result2 = ts.twoSum(new int[]{3, 2, 4}, 6);
    System.out.println(result2[0] + ", " + result2[1]); // expected: 1, 2

    int[] result3 = ts.twoSum(new int[]{3, 3}, 6);
    System.out.println(result3[0] + ", " + result3[1]); // expected: 0, 1
  }
}
