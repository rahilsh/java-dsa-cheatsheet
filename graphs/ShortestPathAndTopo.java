import static java.lang.IO.println;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

void main() {
  int[][] edges = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}};
  int n = 4;
  println("dijkstra=" + Arrays.toString(dijkstra(n, edges, 0)));

  int[][] prereq = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
  println("topo=" + Arrays.toString(topoSort(n, prereq)));
  println("topoCycle=" + Arrays.toString(topoSort(3, new int[][] {{1, 0}, {2, 1}, {0, 2}})));
}

/* Shortest distances from start in O(E log E) time; edges are {u, v, weight},
 * unreachable vertices stay Integer.MAX_VALUE, and large sums are skipped to avoid overflow. */
int[] dijkstra(int n, int[][] edges, int start) {
  Map<Integer, List<int[]>> graph = new HashMap<>();
  for (int[] e : edges) {
    graph.computeIfAbsent(e[0], k -> new ArrayList<>()).add(new int[] {e[1], e[2]});
  }
  int[] dist = new int[n];
  Arrays.fill(dist, Integer.MAX_VALUE);
  dist[start] = 0;
  record Node(int id, int d) {}
  PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.d(), b.d()));
  pq.offer(new Node(start, 0));
  while (!pq.isEmpty()) {
    Node cur = pq.poll();
    if (cur.d() > dist[cur.id()]) {
      continue;
    }
    for (int[] nb : graph.getOrDefault(cur.id(), List.of())) {
      if (cur.d() > Integer.MAX_VALUE - nb[1]) {
        continue;
      }
      int nd = cur.d() + nb[1];
      if (nd < dist[nb[0]]) {
        dist[nb[0]] = nd;
        pq.offer(new Node(nb[0], nd));
      }
    }
  }
  return dist;
}

/* Kahn's algorithm for prerequisites {prereq, course} in O(V + E) time; returns the order,
 * or an empty array when a cycle exists. */
int[] topoSort(int n, int[][] prerequisites) {
  int[] indeg = new int[n];
  Map<Integer, List<Integer>> graph = new HashMap<>();
  for (int[] e : prerequisites) {
    graph.computeIfAbsent(e[1], k -> new ArrayList<>()).add(e[0]);
    indeg[e[0]]++;
  }
  Queue<Integer> q = new ArrayDeque<>();
  for (int i = 0; i < n; i++) {
    if (indeg[i] == 0) {
      q.offer(i);
    }
  }
  int[] order = new int[n];
  int count = 0;
  while (!q.isEmpty()) {
    int u = q.poll();
    order[count++] = u;
    for (int v : graph.getOrDefault(u, List.of())) {
      if (--indeg[v] == 0) {
        q.offer(v);
      }
    }
  }
  return count == n ? order : new int[0];
}
