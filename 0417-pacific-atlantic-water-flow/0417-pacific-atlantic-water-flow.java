class Solution {

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int m = heights.length;
        int n = heights[0].length;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        // Pacific DFS
        for(int col = 0; col < n; col++) {
            dfs(0, col, heights, pacific);
        }

        for(int row = 0; row < m; row++) {
            dfs(row, 0, heights, pacific);
        }

        // Atlantic DFS
        for(int col = 0; col < n; col++) {
            dfs(m - 1, col, heights, atlantic);
        }

        for(int row = 0; row < m; row++) {
            dfs(row, n - 1, heights, atlantic);
        }

        // Find common cells
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    void dfs(int r, int c, int[][] heights, boolean[][] visited) {

        visited[r][c] = true;

        for(int[] d : directions) {

            int nr = r + d[0];
            int nc = c + d[1];

            if(nr < 0 || nc < 0 ||
               nr >= heights.length || nc >= heights[0].length) {
                continue;
            }

            if(visited[nr][nc]) {
                continue;
            }

            if(heights[nr][nc] >= heights[r][c]) {
                dfs(nr, nc, heights, visited);
            }
        }
    }
}