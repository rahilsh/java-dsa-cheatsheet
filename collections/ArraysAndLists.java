import static java.lang.IO.println;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

void main() {
  int[][] intervals = {{1, 3}, {2, 6}, {8, 10}};
  sortIntervals(intervals);
  println(Arrays.deepToString(intervals));

  List<Integer> list = new ArrayList<>();
  list.add(5);
  list.add(1);
  list.add(3);
  println("first=" + list.getFirst() + " last=" + list.getLast());

  int[] arr = toIntArray(list);
  println(Arrays.toString(arr));

  List<Integer> boxed = toBoxed(arr);
  println(boxed);

  int[] filled = new int[4];
  Arrays.fill(filled, -1);
  println("filled=" + Arrays.toString(filled));
  int[] sliced = Arrays.copyOfRange(arr, 1, 3);
  println("slice=" + Arrays.toString(sliced));
}

/* Sorts intervals by start ascending, breaking ties by end descending; O(m log m) time. */
void sortIntervals(int[][] intervals) {
  Arrays.sort(
      intervals,
      Comparator.comparingInt((int[] a) -> a[0])
          .thenComparing((a, b) -> Integer.compare(b[1], a[1])));
}

/* Converts a List<Integer> into a primitive int[] in O(n) time and space. */
int[] toIntArray(List<Integer> list) {
  return list.stream().mapToInt(i -> i).toArray();
}

/* Boxes a primitive int[] into a List<Integer> in O(n) time and space. */
List<Integer> toBoxed(int[] arr) {
  return Arrays.stream(arr).boxed().toList();
}
