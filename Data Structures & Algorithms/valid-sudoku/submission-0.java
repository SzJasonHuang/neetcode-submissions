class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == '.') continue;
                boolean rowValid = isRowValid(board, i, j);
                boolean colValid = isColValid(board, i, j);
                boolean boxValid = isBoxValid(board, i, j);
                if(!colValid || !rowValid || !boxValid) return false;
            }
        }
        return true;
    }

    public boolean isRowValid(char[][] board, int row, int col){
        int num = board[row][col];
        for(int i = 0; i < board[0].length; i++){
            if(col == i) continue;
            int cur = board[row][i];
            if(cur == num) return false;
        }
        return true;
    }
    public boolean isColValid(char[][] board, int row, int col){
        int num = board[row][col];
        for(int i = 0; i < board.length; i++){
            if(row == i) continue;
            int cur = board[i][col];
            if(cur == num) return false;
        }
        return true;
    }
    public boolean isBoxValid(char[][] board, int row, int col){
        int num = board[row][col];
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for(int i = startRow; i < startRow + 3; i++){
            for(int j = startCol; j < startCol + 3; j++){
                if(i == row && j == col) continue;
                int cur = board[i][j];
                if(cur == num) return false;
            }
        }
        return true;
    }
}
