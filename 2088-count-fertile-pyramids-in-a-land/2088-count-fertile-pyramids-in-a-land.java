class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        if (m < 2 || n < 3) {
            return 0;
        }

        int total = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    continue;
                }

                // Expand normal pyramids downward.
                for (int h = 1;
                     r + h < m && c - h >= 0 && c + h < n;
                     h++) {

                    if (!isRowFertile(grid, r + h, c - h, c + h)) {
                        break;
                    }

                    total++;
                }

                // Expand inverse pyramids upward.
                for (int h = 1;
                     r - h >= 0 && c - h >= 0 && c + h < n;
                     h++) {

                    if (!isRowFertile(grid, r - h, c - h, c + h)) {
                        break;
                    }

                    total++;
                }
            }
        }
        return total;
    }

    private boolean isRowFertile(
            int[][] grid, int row, int left, int right) {

        for (int col = left; col <= right; col++) {
            if (grid[row][col] == 0) {
                return false;
            }
        }
        return true;
    }
}