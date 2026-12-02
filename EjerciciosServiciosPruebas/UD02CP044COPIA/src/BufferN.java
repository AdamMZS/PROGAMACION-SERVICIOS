import java.util.ArrayDeque;

public class BufferN {
    private final ArrayDeque<Integer> datos = new ArrayDeque<>();
    private final int capacidad;

    public BufferN(int capacidad) {
        this.capacidad = capacidad;
    }

    public synchronized void poner(int v) throws InterruptedException {
        while (datos.size() == capacidad) wait();   // lleno: espero
        datos.addLast(v);
        notifyAll();
    }

    public synchronized int sacar() throws InterruptedException {
        while (datos.isEmpty()) wait();             // vacío: espero
        int v = datos.removeFirst();
        notifyAll();
        return v;
    }
}