import java.util.Arrays;
import java.util.Map;
import java.util.PriorityQueue;

record Node(int id, int dist) {
}

record Cell(int r, int c) {
}

void main() {
    minHeapDemo();
    maxHeapDemo();
    nodeHeapDemo();
    recordPatternDemo();
}

void minHeapDemo() {
    PriorityQueue<int[]> min = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
    min.offer(new int[]{5, 1});
    min.offer(new int[]{3, 2});
    IO.println("min=" + Arrays.toString(min.poll()));
}

void maxHeapDemo() {
    PriorityQueue<int[]> max = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
    max.offer(new int[]{5, 1});
    max.offer(new int[]{3, 2});
    IO.println("max=" + Arrays.toString(max.poll()));
}

void nodeHeapDemo() {
    PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist(), b.dist()));
    pq.offer(new Node(1, 5));
    IO.println("node=" + pq.poll());
}

void recordPatternDemo() {
    Object obj = new Cell(2, 3);
    if (obj instanceof Cell(int r, int c)) {
        IO.println("record=" + (r + c));
    }
}
