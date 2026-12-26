import static java.lang.IO.println;

import java.util.Arrays;

void main() {
  int[] nums = {1, 2, 3, 4, 5};
  int[][] queries = {{0, 2, 10}, {1, 4, -3}};
  println("afterUpdates=" + Arrays.toString(applyRangeUpdates(nums, queries)));

  int[][] grid = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
  };
  long[][] pref = build2DPrefix(grid);
  println("sum(1,1..2,2)=" + sum2D(pref, 1, 1, 2, 2));
}

/* Applies [l, r] += delta queries via a difference array; O(n + q) time, O(n) space. */
int[] applyRangeUpdates(int[] nums, int[][] queries) {
  int n = nums.length;
  int[] res = new int[n];
  if (n == 0) {
    return res;
  }
  long[] diff = new long[n + 1];
  diff[0] = nums[0];
  for (int i = 1; i < n; i++) {
    diff[i] = (long) nums[i] - nums[i - 1];
  }
  for (int[] q : queries) {
    diff[q[0]] += q[2];
    if (q[1] + 1 < n) {
      diff[q[1] + 1] -= q[2];
    }
  }
  long running = 0;
  for (int i = 0; i < n; i++) {
    running += diff[i];
    res[i] = (int) running;
  }
  return res;
}

/* Builds a 1-indexed 2D prefix sum: pref[r][c] = sum(grid[0..r-1][0..c-1]); O(R*C). */
long[][] build2DPrefix(int[][] grid) {
  int rows = grid.length;
  int cols = rows == 0 ? 0 : grid[0].length;
  long[][] pref = new long[rows + 1][cols + 1];
  for (int r = 0; r < rows; r++) {
    for (int c = 0; c < cols; c++) {
      pref[r + 1][c + 1] = grid[r][c] + pref[r][c + 1] + pref[r + 1][c] - pref[r][c];
    }
  }
  return pref;
}

/* Returns the sum of grid[r1..r2][c1..c2] in O(1) using the prefix table. */
long sum2D(long[][] pref, int r1, int c1, int r2, int c2) {
  return pref[r2 + 1][c2 + 1] - pref[r1][c2 + 1] - pref[r2 + 1][c1] + pref[r1][c1];
}
