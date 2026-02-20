package arrays_strings;

import java.util.HashMap;

public class ContainsDuplicate {
  public boolean containsDuplicate(int[] nums) {
    HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      int currentNum = nums[i];
      if (map.containsKey(currentNum)) {
        return true;
      }
      map.put(currentNum, 1);
    }
    return false;
  }

  public static void main(String[] args) {
    ContainsDuplicate dup = new ContainsDuplicate();

    boolean result1 = dup.containsDuplicate(new int[]{1, 2, 3, 1});
    System.out.println(result1); // expected: true

    boolean result2 = dup.containsDuplicate(new int[]{1, 2, 3, 4});
    System.out.println(result2); // expected: false

    boolean result3 = dup.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2});
    System.out.println(result3); // expected: true
  }
}
