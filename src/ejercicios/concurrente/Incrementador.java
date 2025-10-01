package ejercicios.concurrente;

public class Incrementador extends Thread {
    private final Object contador; // aceptar ambos tipos con instanceof

    public Incrementador(Object contador) {
        this.contador = contador;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            if (contador instanceof ContadorUnsync) {
                ((ContadorUnsync) contador).incrementar();
            } else if (contador instanceof ContadorSync) {
                ((ContadorSync) contador).incrementar();
            }
        }
    }
}
