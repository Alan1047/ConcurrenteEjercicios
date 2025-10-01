package ejercicios.concurrente;

public class MiHilo extends Thread {
    @Override
    public void run() {
        System.out.println("¡Hola desde mi hilo!");
    }
}
