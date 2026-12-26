import java.util.HashSet;
import java.util.Set;

void main() {
    char[][] grid = {
        {'1', '1', '0'},
        {'0', '1', '0'},
        {'1', '0', '1'}
    };
    System.out.println("islands=" + numIslands(grid));
}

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

record Cell(int r, int c) {
}
