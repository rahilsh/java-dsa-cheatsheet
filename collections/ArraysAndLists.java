import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
    int[][] intervals = {{1, 3}, {2, 6}, {8, 10}};
    sortIntervals(intervals);
    IO.println(Arrays.deepToString(intervals));

    List<Integer> list = new ArrayList<>();
    list.add(5);
    list.add(1);
    list.add(3);
    IO.println("first=" + list.getFirst() + " last=" + list.getLast());

    int[] arr = toIntArray(list);
    IO.println(Arrays.toString(arr));

    List<Integer> boxed = toBoxed(arr);
    IO.println(boxed);

    int[] filled = new int[4];
    Arrays.fill(filled, -1);
    IO.println("filled=" + Arrays.toString(filled));
    int[] sliced = Arrays.copyOfRange(arr, 1, 3);
    IO.println("slice=" + Arrays.toString(sliced));
}

void sortIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> a[0] != b[0]
        ? Integer.compare(a[0], b[0])
        : Integer.compare(b[1], a[1]));
}

int[] toIntArray(List<Integer> list) {
    return list.stream().mapToInt(i -> i).toArray();
}

List<Integer> toBoxed(int[] arr) {
    return Arrays.stream(arr).boxed().toList();
}
