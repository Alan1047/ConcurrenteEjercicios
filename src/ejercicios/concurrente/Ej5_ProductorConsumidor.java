package ejercicios.concurrente;

public class Ej5_ProductorConsumidor {
    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer();
        Productor p = new Productor(buffer, 10);
        Consumidor c = new Consumidor(buffer, 10);

        p.start();
        c.start();

        p.join();
        c.join();

        System.out.println("Fin Productor-Consumidor.");
    }
}
