class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') continue;

                int num = ch - '1';
                int box = (r / 3) * 3 + c / 3;
                int mask = 1 << num;

                if ((rows[r] & mask) != 0 ||
                    (cols[c] & mask) != 0 ||
                    (boxes[box] & mask) != 0) {
                    return false;
                }

                rows[r] |= mask;
                cols[c] |= mask;
                boxes[box] |= mask;
            }
        }
        return true;
    }
}