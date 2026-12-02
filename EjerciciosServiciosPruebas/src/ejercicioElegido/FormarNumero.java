package ejercicioElegido;

public class FormarNumero implements Runnable {

    private DividirDecimal dividirDecimal;

    public FormarNumero(DividirDecimal dividirDecimal) {
        this.dividirDecimal = dividirDecimal;
    }

    @Override
    public void run() {
        synchronized (dividirDecimal) {
            try {
                dividirDecimal.wait(); // Esperar a que el hilo DividirNumero termine
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            int decimal = dividirDecimal.getNumero();
            String binario = dividirDecimal.getBinarioParcial();

            System.out.println("El número " + decimal + " en binario es " + binario);
        }
    }
}
