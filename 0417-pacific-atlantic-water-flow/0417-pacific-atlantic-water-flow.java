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

        // Pacific: Top and Left
        for (int i = 0; i < m; i++) {
            dfs(heights, i, 0, pacific);
        }

        for (int j = 0; j < n; j++) {
            dfs(heights, 0, j, pacific);
        }

        // Atlantic: Bottom and Right
        for (int i = 0; i < m; i++) {
            dfs(heights, i, n - 1, atlantic);
        }

        for (int j = 0; j < n; j++) {
            dfs(heights, m - 1, j, atlantic);
        }

        // Find common cells
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    void dfs(int[][] heights, int r, int c,
             boolean[][] visited) {

        int m = heights.length;
        int n = heights[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n)
            return;

        if (visited[r][c])
            return;

        visited[r][c] = true;

        for (int[] d : directions) {

            int nr = r + d[0];
            int nc = c + d[1];

            if (nr >= 0 && nc >= 0 &&
                nr < m && nc < n &&
                !visited[nr][nc] &&
                heights[nr][nc] >= heights[r][c]) {

                dfs(heights, nr, nc, visited);
            }
        }
    }
}