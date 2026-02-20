import java.util.HashMap;

public class ValidAnagram {
  public boolean validAnagram(String s, String t) {

    if (s.length() != t.length()) return false;

    HashMap<Character, Integer> map = new HashMap<>();
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      char d = t.charAt(i);

      map.put(c, map.getOrDefault(c, 0) + 1);
      map.put(d, map.getOrDefault(d, 0) - 1);
    }

    for (int value : map.values()) {
      if (value != 0) return false;
    }

    return true;
  }


  public static void main(String[] args) {
    ValidAnagram service = new ValidAnagram();

    boolean result1 = service.validAnagram("anagram", "nagaram");
    System.out.println(result1);

    boolean result2 = service.validAnagram("rat", "cat");
    System.out.println(result2);

    boolean result3 = service.validAnagram("ab", "cd");
    System.out.println(result3);

    boolean result4 = service.validAnagram("ab", "ba");
    System.out.println(result4);
  }
}
