class Solution {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean visited[][] = new boolean[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0 && !visited[i][j]) {

                    if (!dfs(grid, visited, i, j)) {
                        count++;
                    }

                }
            }

        }
        return count;

    }

    int count;

    boolean dfs(int[][] grid, boolean visited[][], int r, int c) {
        int m = grid.length;
        int n = grid[0].length;
        if (r < 0 || r >= m || c < 0 || c >= n) {
            return true;
        }
        if (visited[r][c] || grid[r][c] == 1) {
            return false;
        }

        visited[r][c] = true;
        boolean down=dfs(grid, visited, r + 1, c);
        boolean up=dfs(grid, visited, r - 1, c);
        boolean right=dfs(grid, visited, r, c + 1);
       boolean left= dfs(grid, visited, r, c - 1);

        return up||down||left||right;
    }

}