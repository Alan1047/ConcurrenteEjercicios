package ejercicios.concurrente;

import java.util.concurrent.*;

public class Ej6_ExecutorsFuture {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Future<Integer> f1 = executor.submit(new TareaSumadora(10));
        Future<Integer> f2 = executor.submit(new TareaSumadora(20));
        Future<Integer> f3 = executor.submit(new TareaSumadora(30));

        System.out.println("Resultado 1: " + f1.get());
        System.out.println("Resultado 2: " + f2.get());
        System.out.println("Resultado 3: " + f3.get());

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}
