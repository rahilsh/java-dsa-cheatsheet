import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
  int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
  int[][] merged = merge(intervals);
  println(Arrays.deepToString(merged));

  int[] nums = {1, 2, 3, 4, 5};
  long[] pref = prefixSum(nums);
  println("range[1..3]=" + rangeSum(pref, 1, 3));
  println("emptyMerge=" + Arrays.deepToString(merge(new int[0][0])));
}

/* Sorts intervals by start and merges overlapping or adjacent ones in place (mutates inputs);
 * O(m log m) time, O(m) result space. */
int[][] merge(int[][] intervals) {
  Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
  List<int[]> res = new ArrayList<>();
  for (int[] iv : intervals) {
    if (res.isEmpty() || res.getLast()[1] < iv[0]) {
      res.add(new int[] {iv[0], iv[1]});
    } else {
      int[] last = res.getLast();
      last[1] = Math.max(last[1], iv[1]);
    }
  }
  return res.toArray(new int[0][]);
}

/* Builds a running-sum array where pref[i + 1] = sum(nums[0..i]) in O(n) time and space. */
long[] prefixSum(int[] nums) {
  int n = nums.length;
  long[] pref = new long[n + 1];
  for (int i = 0; i < n; i++) {
    pref[i + 1] = pref[i] + nums[i];
  }
  return pref;
}

/* Returns the sum of nums[l..r] in O(1) using the prefix-sum array. */
long rangeSum(long[] pref, int l, int r) {
  return pref[r + 1] - pref[l];
}
