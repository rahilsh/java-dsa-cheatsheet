import static java.lang.IO.println;

import java.util.HashMap;
import java.util.Map;

void main() {
  String s = "abcba";
  int limit = 2;
  println("longest=" + longestSubstring(s, limit));

  int[] a = {1, 2, 3, 4, 6};
  int target = 6;
  int[] pair = twoSum(a, target);
  println("pair=(" + pair[0] + "," + pair[1] + ")");
}

/* Sliding window for the longest substring with <= limit distinct chars;
 * O(n) time, O(limit) space. */
int longestSubstring(String s, int limit) {
  Map<Character, Integer> win = new HashMap<>();
  int left = 0;
  int best = 0;
  for (int right = 0; right < s.length(); right++) {
    win.merge(s.charAt(right), 1, Integer::sum);
    while (win.size() > limit) {
      win.merge(
          s.charAt(left),
          -1,
          (old, delta) -> {
            int n = old + delta;
            return n == 0 ? null : n;
          });
      left++;
    }
    best = Math.max(best, right - left + 1);
  }
  return best;
}

/* Two-pointer scan over a sorted array for indices summing to target; O(n) time, O(1) space,
 * or {-1, -1} if none. */
int[] twoSum(int[] a, int target) {
  int left = 0;
  int right = a.length - 1;
  while (left < right) {
    int sum = a[left] + a[right];
    if (sum == target) {
      return new int[] {left, right};
    }
    if (sum < target) {
      left++;
    } else {
      right--;
    }
  }
  return new int[] {-1, -1};
}
