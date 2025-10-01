package ejercicios.concurrente;

import java.util.concurrent.CountDownLatch;

public class TareaInicialLatch extends Thread {
    private final CountDownLatch latch;
    private final String nombre;

    public TareaInicialLatch(CountDownLatch latch, String nombre) {
        this.latch = latch;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            System.out.println("Tarea " + nombre + " iniciando su trabajo...");
            Thread.sleep((long) (Math.random() * 2000));
            System.out.println("Tarea " + nombre + " ha terminado.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            latch.countDown();
        }
    }
}
