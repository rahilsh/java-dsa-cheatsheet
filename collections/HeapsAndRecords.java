import java.util.Arrays;
import java.util.PriorityQueue;
import static java.lang.IO.println;

void main() {
  minHeapDemo();
  maxHeapDemo();
  nodeHeapDemo();
  recordPatternDemo();
}

void minHeapDemo() {
  PriorityQueue<int[]> min = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
  min.offer(new int[] {5, 1});
  min.offer(new int[] {3, 2});
  println("min=" + Arrays.toString(min.poll()));
}

void maxHeapDemo() {
  PriorityQueue<int[]> max = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
  max.offer(new int[] {5, 1});
  max.offer(new int[] {3, 2});
  println("max=" + Arrays.toString(max.poll()));
}

void nodeHeapDemo() {
  PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist(), b.dist()));
  pq.offer(new Node(1, 5));
  println("node=" + pq.poll());
}

void recordPatternDemo() {
  Object obj = new Cell(2, 3);
  if (obj instanceof Cell(int r, int c)) {
    println("record=" + (r + c));
  }
}

record Node(int id, int dist) {}

record Cell(int r, int c) {}
