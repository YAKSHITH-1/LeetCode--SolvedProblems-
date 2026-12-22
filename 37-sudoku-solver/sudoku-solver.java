class Solution {
    public void solveSudoku(char[][] board) {
        boolean[][] row = new boolean[9][10];
        boolean[][] col = new boolean[9][10];
        boolean[][] box = new boolean[9][10];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int n = board[i][j] - '0';
                    row[i][n] = true;
                    col[j][n] = true;
                    box[(i / 3) * 3 + j / 3][n] = true;
                }
            }
        }

        solve(board, row, col, box);
    }

    boolean solve(char[][] b, boolean[][] r, boolean[][] c, boolean[][] box) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (b[i][j] == '.') {
                    int k = (i / 3) * 3 + j / 3;

                    for (int n = 1; n <= 9; n++) {
                        if (!r[i][n] && !c[j][n] && !box[k][n]) {
                            b[i][j] = (char)(n + '0');
                            r[i][n] = c[j][n] = box[k][n] = true;

                            if (solve(b, r, c, box)) return true;

                            b[i][j] = '.';
                            r[i][n] = c[j][n] = box[k][n] = false;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
}