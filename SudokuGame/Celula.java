package SudokuGame;

public class Celula {
    private int valor;
    private boolean fixa; // indica se o número é fixo ou pode ser alterado

    public Celula(int valor, boolean fixa) {
        this.valor = valor;
        this.fixa = fixa;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        if (!fixa) {
            this.valor = valor;
        }
    }

    public boolean isFixa() {
        return fixa;
    }

    @Override
    public String toString() {
        return valor == 0 ? "." : String.valueOf(valor);
    }
}