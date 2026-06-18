public class SudokuSolver {

    static final int SIZE = 9;

    static boolean isSafe(int[][] board, int row, int col, int num) {

        for (int x = 0; x < SIZE; x++) {
            if (board[row][x] == num)
                return false;
        }

        for (int x = 0; x < SIZE; x++) {
            if (board[x][col] == num)
                return false;
        }

        int startRow = row - row % 3;
        int startCol;
        startCol = col - col % 3;

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[startRow + i][startCol + j] == num)
                    return false;

        return true;
    }

    static boolean solveSudoku(int[][] board) {

        int row = -1, col = -1;
        boolean empty = false;

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) {
                    row = i;
                    col = j;
                    empty = true;
                    break;
                }
            }
            if (empty)
                break;
        }

        if (!empty)
            return true;

        for (int num = 1; num <= 9; num++) {
            if (isSafe(board, row, col, num)) {

                board[row][col] = num;

                if (solveSudoku(board))
                    return true;

                board[row][col] = 0;
            }
        }

        return false;
    }

    static void printBoard(int[][] board) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++)
                System.out.print(board[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] board = {
            {0,0,3,0,9,0,0,0,1},
            {0,4,0,1,0,0,8,0,0},
            {8,2,0,0,7,0,0,0,0},
            {0,0,2,0,5,6,0,0,7},
            {0,0,0,0,0,0,0,0,0},
            {0,0,0,0,2,7,0,1,0},
            {0,0,8,0,0,5,0,0,0},
            {1,0,6,0,0,2,0,0,9},
            {0,3,0,0,8,0,7,0,2}
        };

        if (solveSudoku(board)) {
            System.out.println("Solved Sudoku:");
            printBoard(board);
        } else {
            System.out.println("No solution exists.");
        }
    }
}