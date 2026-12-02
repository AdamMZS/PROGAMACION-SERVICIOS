public class Buffer {
    private int dato;
    private boolean lleno = false;

    public synchronized void poner(int valor) throws InterruptedException {
        while (lleno) {          // si ya hay algo, no puedo poner: espero
            wait();
        }
        dato = valor;
        lleno = true;
        notifyAll();             // aviso a los que están esperando
    }

    public synchronized int sacar() throws InterruptedException {
        while (!lleno) {         // si no hay nada, no puedo sacar: espero
            wait();
        }
        lleno = false;
        notifyAll();             // aviso al productor de que hay hueco
        return dato;
    }
}