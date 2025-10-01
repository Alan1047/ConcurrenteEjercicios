package ejercicios.concurrente;

public class Ej2_HilosRunnable {
    public static void main(String[] args) {
        MiTarea tarea = new MiTarea();
        Thread hilo = new Thread(tarea);
        hilo.start();
    }
}
