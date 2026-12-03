package Ejercicio02;

public class Productor extends Thread {
    private final CintaTransportadora cinta;
    private final int idProductor;
    private final int paquetesAProducir;

    public Productor(CintaTransportadora cinta, int idProductor, int paquetesAProducir) {
        this.cinta = cinta;
        this.idProductor = idProductor;
        this.paquetesAProducir = paquetesAProducir;
    }

    @Override
    public void run() {
        try {
            for (int numeroPaquete = 1; numeroPaquete <= paquetesAProducir; numeroPaquete++) {
                String paquete = "pKg p" + idProductor + "-" + numeroPaquete;
                cinta.colocarPaquete(idProductor, paquete);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
