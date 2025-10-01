package ejercicios.concurrente;

public class Productor extends Thread {
    private final Buffer buffer;
    private final int maxProducir;

    public Productor(Buffer buffer, int maxProducir) {
        this.buffer = buffer;
        this.maxProducir = maxProducir;
    }

    @Override
    public void run() {
        for (int i = 1; i <= maxProducir; i++) {
            buffer.put(i);
            try {
                Thread.sleep((long)(Math.random() * 200));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

