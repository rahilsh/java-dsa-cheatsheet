import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Queue;

void main() {
    Queue<Integer> q = new ArrayDeque<>();
    q.offer(1);
    q.offer(2);
    IO.println("queue=" + q.poll());

    Deque<Integer> st = new ArrayDeque<>();
    st.push(10);
    st.push(20);
    IO.println("stack=" + st.peek());
    st.pop();

    int[] nums = {2, 1, 2, 4, 3};
    IO.println("nextGreater=" + Arrays.toString(nextGreater(nums)));
}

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
