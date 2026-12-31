class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int fresh = scan(grid, q);
        int min = 0;

        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        while (!q.isEmpty() && fresh > 0) {

            for (int i = q.size(); i > 0; i--) {
                int[] cur = q.remove();
                int x = cur[0];
                int y = cur[1];

                for (int[] dir : directions) {
                    int nx = x + dir[0];
                    int ny = y + dir[1];

                    if (nx >= 0 && nx < grid.length &&
                        ny >= 0 && ny < grid[0].length &&
                        grid[nx][ny] == 1) {

                        grid[nx][ny] = 2;
                        q.add(new int[]{nx, ny});
                        fresh--;
                    }
                }
            }

            min++;
        }

        return fresh == 0 ? min : -1;
    }

    private int scan(int[][] grid, Queue<int[]> q) {
        int fresh = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        return fresh;
    }
}