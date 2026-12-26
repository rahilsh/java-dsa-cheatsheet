import static java.lang.IO.println;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

void main() {
  char[][] grid = {
    {'1', '1', '0'},
    {'0', '1', '0'},
    {'1', '0', '1'}
  };
  char[][] pathGrid = {
    {'1', '1', '0'},
    {'0', '1', '1'},
    {'0', '0', '1'}
  };
  println("islands=" + numIslands(grid));
  println("bfs=" + bfsShortestPath(grid));
  println("bfsPath=" + bfsShortestPath(pathGrid));
  println("emptyIslands=" + numIslands(new char[0][0]));
  println("blockedBfs=" + bfsShortestPath(new char[][] {{'0'}}));
}

/* Counts '1' regions with DFS flood fill in O(R*C) time and space; returns 0 for an empty grid. */
int numIslands(char[][] grid) {
  int rows = grid.length;
  if (rows == 0 || grid[0].length == 0) {
    return 0;
  }
  int cols = grid[0].length;
  int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  Set<GridCell> visited = new HashSet<>();
  int count = 0;
  for (int r = 0; r < rows; r++) {
    for (int c = 0; c < cols; c++) {
      if (grid[r][c] == '1' && visited.add(new GridCell(r, c))) {
        count++;
        dfs(grid, r, c, dirs, rows, cols, visited);
      }
    }
  }
  return count;
}

/* Recursively visits all 4-directionally connected '1' cells from (r, c); O(R*C) worst case. */
void dfs(char[][] grid, int r, int c, int[][] dirs, int rows, int cols, Set<GridCell> visited) {
  for (int[] d : dirs) {
    int nr = r + d[0];
    int nc = c + d[1];
    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
      GridCell next = new GridCell(nr, nc);
      if (visited.add(next)) {
        dfs(grid, nr, nc, dirs, rows, cols, visited);
      }
    }
  }
}

/* Returns the fewest steps from top-left to bottom-right through '1's in O(R*C) time/space,
 * or -1 when no path exists or the start is blocked. */
int bfsShortestPath(char[][] grid) {
  int rows = grid.length;
  if (rows == 0 || grid[0].length == 0 || grid[0][0] != '1') {
    return -1;
  }
  int cols = grid[0].length;
  int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  Set<GridCell> visited = new HashSet<>();
  Queue<GridCell> q = new ArrayDeque<>();
  GridCell start = new GridCell(0, 0);
  visited.add(start);
  q.offer(start);
  int steps = 0;
  while (!q.isEmpty()) {
    int size = q.size();
    for (int i = 0; i < size; i++) {
      GridCell curr = q.poll();
      if (curr.r() == rows - 1 && curr.c() == cols - 1) {
        return steps;
      }
      for (int[] d : dirs) {
        int nr = curr.r() + d[0];
        int nc = curr.c() + d[1];
        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
          GridCell next = new GridCell(nr, nc);
          if (visited.add(next)) {
            q.offer(next);
          }
        }
      }
    }
    steps++;
  }
  return -1;
}

/* Record holding a grid cell's row and column, used as a visited-set key. */
record GridCell(int r, int c) {}
