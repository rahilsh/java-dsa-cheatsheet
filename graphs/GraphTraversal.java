import static java.lang.IO.println;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

void main() {
  int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
  int n = 4;
  Map<Integer, List<Integer>> graph = buildGraph(edges, n);
  println("bfs=" + bfs(graph, 0));
  println("hasCycle=" + hasCycle(graph, n));
}

/* Builds an undirected adjacency-list graph for vertices 0..n-1 in O(V + E) time and space. */
Map<Integer, List<Integer>> buildGraph(int[][] edges, int n) {
  Map<Integer, List<Integer>> graph = new HashMap<>();
  for (int i = 0; i < n; i++) {
    graph.put(i, new ArrayList<>());
  }
  for (int[] e : edges) {
    graph.computeIfAbsent(e[0], k -> new ArrayList<>()).add(e[1]);
    graph.computeIfAbsent(e[1], k -> new ArrayList<>()).add(e[0]);
  }
  return graph;
}

/* Traverses the graph from start with BFS in O(V + E) time, returning reachable vertices. */
Set<Integer> bfs(Map<Integer, List<Integer>> graph, int start) {
  Queue<Integer> q = new ArrayDeque<>();
  Set<Integer> seen = new HashSet<>();
  q.offer(start);
  seen.add(start);
  while (!q.isEmpty()) {
    int curr = q.poll();
    for (int nei : graph.getOrDefault(curr, List.of())) {
      if (seen.add(nei)) {
        q.offer(nei);
      }
    }
  }
  return seen;
}

/* Detects a cycle via DFS from every unvisited vertex; O(V + E) time, O(V) recursion space. */
boolean hasCycle(Map<Integer, List<Integer>> graph, int n) {
  boolean[] vis = new boolean[n];
  for (int i = 0; i < n; i++) {
    if (!vis[i] && dfsCycle(graph, i, -1, vis)) {
      return true;
    }
  }
  return false;
}

/* DFS helper detecting a cycle via an edge to a visited neighbor other than parent; O(V + E). */
boolean dfsCycle(Map<Integer, List<Integer>> graph, int u, int parent, boolean[] vis) {
  vis[u] = true;
  for (int v : graph.getOrDefault(u, List.of())) {
    if (!vis[v]) {
      if (dfsCycle(graph, v, u, vis)) {
        return true;
      }
    } else if (v != parent) {
      return true;
    }
  }
  return false;
}
