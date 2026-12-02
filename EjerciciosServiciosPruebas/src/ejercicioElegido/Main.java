package ejercicioElegido;

public class Main {
    public static void main(String[] args) {

        int decimal = 2047;

        DividirDecimal dividir = new DividirDecimal(decimal);

        FormarNumero juntar = new FormarNumero(dividir);

        Thread hiloDividir = new Thread(dividir);
        Thread hiloJuntar = new Thread(juntar);

        hiloDividir.start();
        hiloJuntar.start();

        try {
            hiloDividir.join(); // Espero a que el hilo dividir termine

            synchronized (dividir) { // Sincronizo esto para que el hilo juntar no se ejecute antes de que el hilo dividir termine
                dividir.notify();
            }

            hiloJuntar.join(); // Espero a que el hilo juntar termine

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
