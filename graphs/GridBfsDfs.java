import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import static java.lang.IO.println;

void main() {
  char[][] grid = {
    {'1', '1', '0'},
    {'0', '1', '0'},
    {'1', '0', '1'}
  };
  println("islands=" + numIslands(grid));
  println("bfs=" + bfsShortestPath(grid));
}

/* Counts connected components of '1' cells using DFS flood fill. */
int numIslands(char[][] grid) {
  int rows = grid.length;
  int cols = grid[0].length;
  int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  Set<Cell> visited = new HashSet<>();
  int count = 0;
  for (int r = 0; r < rows; r++) {
    for (int c = 0; c < cols; c++) {
      if (grid[r][c] == '1' && visited.add(new Cell(r, c))) {
        count++;
        dfs(grid, r, c, dirs, rows, cols, visited);
      }
    }
  }
  return count;
}

/* Recursively visits all 4-directionally connected '1' cells from (r, c). */
void dfs(char[][] grid, int r, int c, int[][] dirs, int rows, int cols, Set<Cell> visited) {
  for (int[] d : dirs) {
    int nr = r + d[0];
    int nc = c + d[1];
    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
      Cell next = new Cell(nr, nc);
      if (visited.add(next)) {
        dfs(grid, nr, nc, dirs, rows, cols, visited);
      }
    }
  }
}

/* Returns the fewest steps from the top-left to bottom-right cell through '1's,
 * or -1 when no path exists. */
int bfsShortestPath(char[][] grid) {
  int rows = grid.length;
  int cols = grid[0].length;
  int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  Set<Cell> visited = new HashSet<>();
  Queue<Cell> q = new ArrayDeque<>();
  Cell start = new Cell(0, 0);
  visited.add(start);
  q.offer(start);
  int steps = 0;
  while (!q.isEmpty()) {
    int size = q.size();
    for (int i = 0; i < size; i++) {
      Cell curr = q.poll();
      if (curr.r() == rows - 1 && curr.c() == cols - 1) {
        return steps;
      }
      for (int[] d : dirs) {
        int nr = curr.r() + d[0];
        int nc = curr.c() + d[1];
        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
          Cell next = new Cell(nr, nc);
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
record Cell(int r, int c) {}
