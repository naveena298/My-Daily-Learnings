class sudoku_solver_1D_arr {
    // Fills 1D trackers ONLY for the current cell's row, col, and 3x3 box
    public static void arr_fill(int[][] arr, int row, int col, boolean[] b_r, boolean[] b_c, boolean[] b_sa) {
        // 1. Reset all trackers to false first
        for (int i = 1; i <= 9; i++) {
            b_r[i] = false;
            b_c[i] = false;
            b_sa[i] = false;
        }

        // 2. Track digits in the current row
        for (int c = 0; c < 9; c++) {
            if (arr[row][c] != 0) {
                b_r[arr[row][c]] = true;
            }
        }

        // 3. Track digits in the current column
        for (int r = 0; r < 9; r++) {
            if (arr[r][col] != 0) {
                b_c[arr[r][col]] = true;
            }
        }

        // 4. Track digits in the current 3x3 box
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;
        for (int wr = 0; wr < 3; wr++) {
            for (int wc = 0; wc < 3; wc++) {
                int val = arr[sr + wr][sc + wc];
                if (val != 0) {
                    b_sa[val] = true;
                }
            }
        }
    }

    private static boolean is_safe(boolean[] b_r, boolean[] b_c, boolean[] b_sa, int curr) {
        return !b_r[curr] && !b_c[curr] && !b_sa[curr];
    }

    public static boolean solver(int[][] arr, int row, int col) {
        // Base case: finished all rows
        if (row == 9) {
            return true;
        }

        // Next cell coordinates
        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col == 8) ? 0 : col + 1;

        // Skip pre-filled cells
        if (arr[row][col] != 0) {
            return solver(arr, nextRow, nextCol);
        }

        // Local 1D arrays created specifically for this (row, col)
        boolean[] b_r = new boolean[10];
        boolean[] b_c = new boolean[10];
        boolean[] b_sa = new boolean[10];
        arr_fill(arr, row, col, b_r, b_c, b_sa);

        for (int curr = 1; curr <= 9; curr++) {
            if (is_safe(b_r, b_c, b_sa, curr)) {
                arr[row][col] = curr;

                if (solver(arr, nextRow, nextCol)) {
                    return true;
                }

                // Backtrack: only need to reset the board cell!
                // (The next cell will build its own fresh b_r, b_c, b_sa)
                arr[row][col] = 0;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[][] board = {
            {0, 0, 3, 0, 2, 0, 6, 0, 0},
            {9, 0, 0, 3, 0, 5, 0, 0, 1},
            {0, 0, 1, 8, 0, 6, 4, 0, 0},
            {0, 0, 8, 1, 0, 2, 9, 0, 0},
            {7, 0, 0, 0, 0, 0, 0, 0, 8},
            {0, 0, 6, 7, 0, 8, 2, 0, 0},
            {0, 0, 2, 6, 0, 9, 5, 0, 0},
            {8, 0, 0, 2, 0, 3, 0, 0, 9},
            {0, 0, 5, 0, 1, 0, 3, 0, 0}
        };

        if (solver(board, 0, 0)) {
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    System.out.print(board[r][c] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("No solution exists.");
        }
    }
}
