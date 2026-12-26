import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
    int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
    int[][] merged = merge(intervals);
    System.out.println(Arrays.deepToString(merged));

    int[] nums = {1, 2, 3, 4, 5};
    long[] pref = prefixSum(nums);
    System.out.println("range[1..3]=" + rangeSum(pref, 1, 3));
}

int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    List<int[]> res = new ArrayList<>();
    for (int[] iv : intervals) {
        if (res.isEmpty() || res.getLast()[1] < iv[0]) {
            res.add(iv);
        } else {
            res.getLast()[1] = Math.max(res.getLast()[1], iv[1]);
        }
    }
    return res.toArray(new int[0][]);
}

long[] prefixSum(int[] nums) {
    int n = nums.length;
    long[] pref = new long[n + 1];
    for (int i = 0; i < n; i++) {
        pref[i + 1] = pref[i] + nums[i];
    }
    return pref;
}

long rangeSum(long[] pref, int l, int r) {
    return pref[r + 1] - pref[l];
}
