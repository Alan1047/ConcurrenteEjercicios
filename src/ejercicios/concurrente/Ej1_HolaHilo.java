package ejercicios.concurrente;

public class Ej1_HolaHilo {
    public static void main(String[] args) {
        MiHilo hilo = new MiHilo();
        hilo.start(); // lanza un hilo nuevo
        // hilo.run(); // <-- prueba comentar la línea de arriba y descomentar ésta para ver la diferencia
    }
}
