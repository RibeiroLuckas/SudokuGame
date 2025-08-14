package SudokuGame;

public class Sudoku {
    private Celula[][] grid;

    public Sudoku() {
        grid = new Celula[9][9];
        // inicializa todas as células como vazias
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                grid[i][j] = new Celula(0, false);
            }
        }
    }

    public void setCelula(int linha, int coluna, int valor, boolean fixa) {
        grid[linha][coluna] = new Celula(valor, fixa);
    }

    public Celula getCelula(int linha, int coluna) {
        return grid[linha][coluna];
    }

    public void imprimirTabuleiro() {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    // método simples de verificação se o valor pode ser colocado (linha, coluna, bloco)
    public boolean podeColocar(int linha, int coluna, int valor) {
        for (int i = 0; i < 9; i++) {
            if (grid[linha][i].getValor() == valor || grid[i][coluna].getValor() == valor) return false;
        }
        int startLinha = (linha / 3) * 3;
        int startColuna = (coluna / 3) * 3;
        for (int i = startLinha; i < startLinha + 3; i++) {
            for (int j = startColuna; j < startColuna + 3; j++) {
                if (grid[i][j].getValor() == valor) return false;
            }
        }
        return true;
    }
}