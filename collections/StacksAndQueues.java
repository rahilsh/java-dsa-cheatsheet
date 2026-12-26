import static java.lang.IO.println;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Queue;

void main() {
  Queue<Integer> q = new ArrayDeque<>();
  q.offer(1);
  q.offer(2);
  println("queue=" + q.poll());

  Deque<Integer> st = new ArrayDeque<>();
  st.push(10);
  st.push(20);
  println("stack=" + st.peek());
  st.pop();

  int[] nums = {2, 1, 2, 4, 3};
  println("nextGreater=" + Arrays.toString(nextGreater(nums)));
}

/* Uses a monotonic decreasing stack of indices to find the next greater value for each
 * element in O(n) time and space; leaves -1 where none exists. */
int[] nextGreater(int[] nums) {
  int n = nums.length;
  int[] res = new int[n];
  Arrays.fill(res, -1);
  Deque<Integer> st = new ArrayDeque<>();
  for (int i = 0; i < n; i++) {
    while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
      res[st.pop()] = nums[i];
    }
    st.push(i);
  }
  return res;
}
