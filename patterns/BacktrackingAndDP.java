import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

void main() {
    int[] nums = {1, 2, 3};
    System.out.println("subsets=" + subsets(nums));

    int n = 5;
    int[] cost = {1, 2, 3, 4, 5};
    System.out.println("dp=" + climb(n, cost));
}

List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    backtrack(res, path, nums, 0);
    return res;
}

void backtrack(List<List<Integer>> res, List<Integer> path, int[] nums, int start) {
    res.add(new ArrayList<>(path));
    for (int i = start; i < nums.length; i++) {
        path.add(nums[i]);
        backtrack(res, path, nums, i + 1);
        path.remove(path.size() - 1);
    }
}

int climb(int n, int[] cost) {
    Map<State, Integer> memo = new HashMap<>();
    return dp(n, cost, memo);
}

int dp(int i, int[] cost, Map<State, Integer> memo) {
    if (i <= 0) {
        return 0;
    }
    State key = new State(i);
    if (memo.containsKey(key)) {
        return memo.get(key);
    }
    int res = dp(i - 1, cost, memo) + cost[i - 1];
    if (i >= 2) {
        res = Math.min(res, dp(i - 2, cost, memo) + cost[i - 1]);
    }
    memo.put(key, res);
    return res;
}

record State(int i) {
}
