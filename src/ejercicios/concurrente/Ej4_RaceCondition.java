package ejercicios.concurrente;

public class Ej4_RaceCondition {
    public static void main(String[] args) throws InterruptedException {
        ContadorUnsync contador = new ContadorUnsync();
        Incrementador[] hilos = new Incrementador[5];

        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Incrementador(contador);
            hilos[i].start();
        }

        for (Incrementador h : hilos) {
            h.join();
        }

        System.out.println("Valor final (esperado 5000): " + contador.getValor());
    }
}
