/*
Sudoku Solver (Java)
---

Core Idea

Instead of scanning the entire row, column, and 3×3 subgrid every time we test a digit (27 checks), we maintain three boolean trackers so every safety check happens in **$O(1)$ time**:


 `b_r[row][num]`  Is `num` already used in `row`?     ==> `boolean[9][10]` 
 `b_c[col][num]`  Is `num` already used in `col`?     ==>`boolean[9][10]` 
 `b_sa[box][num]` Is `num` already used in 3×3 `box`? ==> `boolean[9][10]` 

> **Why `[9][10]`?**  
> - `9` → indices `0..8` represent the 9 rows, columns, and 3×3 boxes.  
> - `10` → indices `1..9` map directly to digits `1..9` (index `0` is left unused to avoid `num - 1`).

---

The Box Index Formula

To map any cell `(row, col)` to its 3×3 subgrid index (`0` to `8`):
box = (row / 3) * 3 + (col / 3);


How It Works
1.arr_fill() (Run once upfront):
  Scans the initial board and marks all pre-filled clues (val != 0) as true in b_r, b_c, and b_sa.
2.is_safe():
  Checks if digit curr is unused in the cell's row, column, and 3×3 box:
  => return !b_r[row][curr] && !b_c[col][curr] && !b_sa[box][curr];
3.solver() (Recursive Backtracking):
  Base case: If row == 9, all rows are filled → return true.
  Next cell: Wrap to (row + 1, 0) when col == 8, 
  otherwise move to (row, col + 1).
  Skip clues: If arr[row][col] != 0, leave it untouched and recurse to the next cell.
  Do → Recurse → Undo:Place curr (1..9) if safe and mark all 3 trackers true.Recurse to the next cell. 
  If it returns true, propagate true immediately.
  Otherwise, backtrack: reset arr[row][col] = 0 and mark all 3 trackers false.If digits 1..9 all fail, return false to trigger backtracking in the previous cell.
*/

class sudoku_solver {
    // 2D boolean arrays: [row/col/box index 0..8][digit 1..9]
    public static void arr_fill(int[][] arr, boolean[][] b_r, boolean[][] b_c, boolean[][] b_sa) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int val = arr[row][col];
                if (val != 0) {
                    int box = (row / 3) * 3 + (col / 3);
                    b_r[row][val] = true;
                    b_c[col][val] = true;
                    b_sa[box][val] = true;
                }
            }
        }
    }

    private static boolean is_safe(boolean[][] b_r, boolean[][] b_c, boolean[][] b_sa, int row, int col, int curr) {
        int box = (row / 3) * 3 + (col / 3);
        return !b_r[row][curr] && !b_c[col][curr] && !b_sa[box][curr];
    }

    public static boolean solver(int[][] arr, boolean[][] b_r, boolean[][] b_c, boolean[][] b_sa, int row, int col) {
        // Finished all rows
        if (row == 9) {
            return true;
        }

        // Move to next column, or wrap to next row
        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col == 8) ? 0 : col + 1;

        // Skip cells that are already filled
        if (arr[row][col] != 0) {
            return solver(arr, b_r, b_c, b_sa, nextRow, nextCol);
        }

        int box = (row / 3) * 3 + (col / 3);

        // Try digits 1 to 9
        for (int curr = 1; curr <= 9; curr++) {
            if (is_safe(b_r, b_c, b_sa, row, col, curr)) {
                // Place digit and mark as used
                arr[row][col] = curr;
                b_r[row][curr] = true;
                b_c[col][curr] = true;
                b_sa[box][curr] = true;

                // Recurse to the next cell
                if (solver(arr, b_r, b_c, b_sa, nextRow, nextCol)) {
                    return true;
                }

                // Backtrack: undo the choice
                arr[row][col] = 0;
                b_r[row][curr] = false;
                b_c[col][curr] = false;
                b_sa[box][curr] = false;
            }
        }

        return false; // Trigger backtracking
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

        boolean[][] b_r = new boolean[9][10];
        boolean[][] b_c = new boolean[9][10];
        boolean[][] b_sa = new boolean[9][10];

        arr_fill(board, b_r, b_c, b_sa);

        if (solver(board, b_r, b_c, b_sa, 0, 0)) {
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
