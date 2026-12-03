package Ejercicio02;

public class Consumidor extends Thread {
    private final CintaTransportadora cinta;
    private final int idConsumidor;
    private final int paquetesARetirar;

    public Consumidor(CintaTransportadora cinta, int idConsumidor, int paquetesARetirar) {
        this.cinta = cinta;
        this.idConsumidor = idConsumidor;
        this.paquetesARetirar = paquetesARetirar;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < paquetesARetirar; i++) {
                cinta.retirarPaquete(idConsumidor);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);

        }
    }
}
