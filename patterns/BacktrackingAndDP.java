import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

void main() {
  int[] nums = {1, 2, 3};
  println("subsets=" + subsets(nums));

  int[] coins = {1, 3, 4};
  println("coins=" + coinChange(coins, 6));
}

/* Generates all 2^n subsets of nums via backtracking; O(2^n * n) time and space. */
List<List<Integer>> subsets(int[] nums) {
  List<List<Integer>> res = new ArrayList<>();
  List<Integer> path = new ArrayList<>();
  backtrack(res, path, nums, 0);
  return res;
}

/* Collects the current path and recurses over elements from start in O(2^n) calls, O(n) depth. */
void backtrack(List<List<Integer>> res, List<Integer> path, int[] nums, int start) {
  res.add(new ArrayList<>(path));
  for (int i = start; i < nums.length; i++) {
    path.add(nums[i]);
    backtrack(res, path, nums, i + 1);
    path.removeLast();
  }
}

/* Returns the fewest coins to make amount in O(n * amount) time, or -1 if impossible. */
int coinChange(int[] coins, int amount) {
  Map<State, Integer> memo = new HashMap<>();
  int res = dp(0, amount, coins, memo);
  return res >= Integer.MAX_VALUE / 2 ? -1 : res;
}

/* Memoized recursion for the minimum coins to make rem using coins from idx onward;
 * O(1) per state, O(n * amount) states. */
int dp(int idx, int rem, int[] coins, Map<State, Integer> memo) {
  if (rem == 0) {
    return 0;
  }
  if (idx == coins.length || rem < 0) {
    return Integer.MAX_VALUE / 2;
  }
  State key = new State(idx, rem);
  if (memo.containsKey(key)) {
    return memo.get(key);
  }
  int take = 1 + dp(idx, rem - coins[idx], coins, memo);
  int skip = dp(idx + 1, rem, coins, memo);
  int res = Math.min(take, skip);
  memo.put(key, res);
  return res;
}

/* Memoization key pairing the current coin index with the remaining amount. */
record State(int idx, int rem) {}
