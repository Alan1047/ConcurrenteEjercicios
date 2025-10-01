package ejercicios.concurrente;

public class Consumidor extends Thread {
    private final Buffer buffer;
    private final int maxConsumir;

    public Consumidor(Buffer buffer, int maxConsumir) {
        this.buffer = buffer;
        this.maxConsumir = maxConsumir;
    }

    @Override
    public void run() {
        for (int i = 0; i < maxConsumir; i++) {
            int v = buffer.get();
            // procesar v...
            try {
                Thread.sleep((long)(Math.random() * 300));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
