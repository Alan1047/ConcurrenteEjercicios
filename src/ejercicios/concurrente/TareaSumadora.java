package ejercicios.concurrente;

import java.util.concurrent.Callable;

public class TareaSumadora implements Callable<Integer> {
    private final int numero;

    public TareaSumadora(int numero) {
        this.numero = numero;
    }

    @Override
    public Integer call() throws Exception {
        int suma = 0;
        for (int i = 0; i <= numero; i++) {
            suma += i;
            Thread.sleep(10); // simula trabajo
        }
        System.out.println("Suma de " + numero + " calculada.");
        return suma;
    }
}
