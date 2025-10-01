package ejercicios.concurrente;

public class HiloContador extends Thread {
    private final String nombre;

    public HiloContador(String nombre) {
        super(nombre); // opcional: da nombre al Thread
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hilo " + nombre + " - iteración: " + i + " (Thread: " + Thread.currentThread().getName() + ")");
            try {
                Thread.sleep(100); // pausa para ver concurrencia
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
