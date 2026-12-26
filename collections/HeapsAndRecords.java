import static java.lang.IO.println;

import java.util.Arrays;
import java.util.PriorityQueue;

void main() {
  minHeapDemo();
  maxHeapDemo();
  nodeHeapDemo();
}

/* Demonstrates a min-heap ordering int[] pairs by their first element. */
void minHeapDemo() {
  PriorityQueue<int[]> min = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
  min.offer(new int[] {5, 1});
  min.offer(new int[] {3, 2});
  println("min=" + Arrays.toString(min.poll()));
}

/* Demonstrates a max-heap ordering int[] pairs by their first element. */
void maxHeapDemo() {
  PriorityQueue<int[]> max = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
  max.offer(new int[] {5, 1});
  max.offer(new int[] {3, 2});
  println("max=" + Arrays.toString(max.poll()));
}

/* Orders Node records in a priority queue by ascending dist and polls the smallest. */
void nodeHeapDemo() {
  PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist(), b.dist()));
  pq.offer(new Node(1, 5));
  println("node=" + pq.poll());
}

/* Record holding a node id and its distance, used for heap ordering. */
record Node(int id, int dist) {}

