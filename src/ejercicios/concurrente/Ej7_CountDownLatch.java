package ejercicios.concurrente;

import java.util.concurrent.CountDownLatch;

public class Ej7_CountDownLatch {
    public static void main(String[] args) throws InterruptedException {
        int numeroDeTareas = 3;
        CountDownLatch latch = new CountDownLatch(numeroDeTareas);

        for (int i = 1; i <= numeroDeTareas; i++) {
            new TareaInicialLatch(latch, "Tarea-" + i).start();
        }

        System.out.println("Hilo principal esperando a que las tareas terminen...");
        latch.await();
        System.out.println("Todas las tareas han terminado. Hilo principal continuando.");
    }
}
