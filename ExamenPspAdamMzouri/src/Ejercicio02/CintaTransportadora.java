package Ejercicio02;

import java.util.LinkedList;
import java.util.Objects;

public class CintaTransportadora {
    private static final int CAPACIDAD_MAXIMA = 3;
    private final LinkedList<String> paquetes = new LinkedList<>();

    public synchronized void colocarPaquete(int idProductor, String paquete) throws InterruptedException {
        if (paquete==null){
            throw new NullPointerException("El paquete no puede ser null");
        }
        while (paquetes.size() >= CAPACIDAD_MAXIMA) {
            wait();
        }

        paquetes.addLast(paquete);
        System.out.printf("Productor %d coloca Pkg-P%d-%d %s en cinta (%d/%d) %n",
                idProductor,idProductor,idProductor, paquete, paquetes.size(), CAPACIDAD_MAXIMA,idProductor,idProductor);
        notifyAll();
    }

    public synchronized String retirarPaquete(int idConsumidor) throws InterruptedException {
        while (paquetes.isEmpty()) {
            wait();
        }

        String paquete = paquetes.removeFirst();
        System.out.printf("Consumidor %d retira %s de cinta (%d/%d)%n",
                idConsumidor, paquete, paquetes.size(), CAPACIDAD_MAXIMA);
        notifyAll();
        return paquete;
    }
}
