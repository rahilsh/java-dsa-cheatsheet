import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

void main() {
    int[][] intervals = {{1, 3}, {2, 6}, {8, 10}};
    sortIntervals(intervals);
    System.out.println(Arrays.deepToString(intervals));

    List<Integer> list = new ArrayList<>();
    list.add(5);
    list.add(1);
    list.add(3);
    System.out.println("first=" + list.getFirst() + " last=" + list.getLast());

    int[] arr = toIntArray(list);
    System.out.println(Arrays.toString(arr));

    List<Integer> boxed = toBoxed(arr);
    System.out.println(boxed);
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
