import java.util.Map;
import java.util.PriorityQueue;

void main() {
    PriorityQueue<int[]> min = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
    min.offer(new int[]{5, 1});
    min.offer(new int[]{3, 2});
    System.out.println("min=" + java.util.Arrays.toString(min.poll()));

    PriorityQueue<int[]> max = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
    max.offer(new int[]{5, 1});
    max.offer(new int[]{3, 2});
    System.out.println("max=" + java.util.Arrays.toString(max.poll()));

    record Node(int id, int dist) {
    }
    PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist(), b.dist()));
    pq.offer(new Node(1, 5));
    System.out.println("node=" + pq.poll());

    record Cell(int r, int c) {
    }
    Object obj = new Cell(2, 3);
    if (obj instanceof Cell(int r, int c)) {
        System.out.println("record=" + (r + c));
    }
}
