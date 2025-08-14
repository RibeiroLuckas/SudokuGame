package SudokuGame;

public class Main {
    public static void main(String[] args) {
        Sudoku sudoku = new Sudoku();

        // exemplo de preenchimento inicial
        // 0,0;4,false 1,0;7,false ... conforme os argumentos fornecidos
        sudoku.setCelula(0, 0, 4, false);
        sudoku.setCelula(0, 1, 7, false);
        sudoku.setCelula(0, 2, 9, true);
        sudoku.setCelula(0, 3, 5, false);
        sudoku.setCelula(0, 4, 8, true);
        sudoku.setCelula(0, 5, 6, true);
        sudoku.setCelula(0, 6, 2, true);
        sudoku.setCelula(0, 7, 3, false);
        sudoku.setCelula(0, 8, 1, false);

        // você pode continuar preenchendo o restante das células com base nos argumentos que você forneceu

        System.out.println("=== Sudoku Inicial ===");
        sudoku.imprimirTabuleiro();
    }
}
