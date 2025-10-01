package ejercicios.concurrente;

public class Ej3_MultiplesHilos {
    public static void main(String[] args) {
        new HiloContador("Uno").start();
        new HiloContador("Dos").start();
        new HiloContador("Tres").start();
    }
}
