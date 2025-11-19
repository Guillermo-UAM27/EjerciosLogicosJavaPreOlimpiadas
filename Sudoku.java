public class Sudoku {
    private int[][] sudoku;

    public Sudoku(int[][] sudoku) {
        this.sudoku = sudoku;
    }

    public boolean resolverSudoku() {
        for (int fila = 0; fila < 9; fila++) {
            for (int col = 0; col < 9; col++) {
                if (sudoku[fila][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (esValido(fila, col, num)) {
                            sudoku[fila][col] = num;
                            if (resolverSudoku()) {
                                return true;
                            }
                            sudoku[fila][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean esValido(int fila, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (sudoku[fila][i] == num || sudoku[i][col] == num) {
                return false;
            }
        }

        int startRow = fila / 3 * 3;
        int startCol = col / 3 * 3;
        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (sudoku[i][j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    public void imprimirSudoku() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(sudoku[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] sudoku = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        Sudoku sudokuSolver = new Sudoku(sudoku);
        if (sudokuSolver.resolverSudoku()) {
            sudokuSolver.imprimirSudoku();
        } else {
            System.out.println("No se puede resolver el Sudoku.");
        }
    }
}
