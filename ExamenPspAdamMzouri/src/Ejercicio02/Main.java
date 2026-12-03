package Ejercicio02;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int paquetesPorProductor = 6;
        int paquetesPorConsumidor = 4;
        CintaTransportadora cinta = new CintaTransportadora();
        Productor[] productores = new Productor[2];
        Consumidor[] consumidores = new Consumidor[3];

        for (int i = 0; i < productores.length; i++) {
            productores[i] = new Productor(cinta, i + 1, paquetesPorProductor);
        }

        for (int i = 0; i < consumidores.length; i++) {
            consumidores[i] = new Consumidor(cinta, i + 1, paquetesPorConsumidor);
        }

        for (Productor productor : productores) {
            productor.start();
        }
        for (Consumidor consumidor : consumidores) {
            consumidor.start();
        }

        for (Productor productor : productores) {
            productor.join();
        }
        for (Consumidor consumidor : consumidores) {
            consumidor.join();
        }
        System.out.println("Produccion y consumo completados sin bloqueos");
    }
}