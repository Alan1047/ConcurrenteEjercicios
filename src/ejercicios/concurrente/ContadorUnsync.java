package ejercicios.concurrente;

public class ContadorUnsync {
    private int valor = 0;
    public void incrementar() {
        valor++;
    }
    public int getValor() {
        return valor;
    }
}
