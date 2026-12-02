public class Main3 {
    static int sumaTotal = 0;                        // compartida entre consumidores
    static final Object lockSuma = new Object();

    public static void main(String[] args) throws InterruptedException {
        BufferN buf = new BufferN(3);

        Runnable productor = () -> {
            try {
                for (int i = 1; i <= 10; i++) buf.poner(i);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable consumidor = () -> {
            try {
                for (int i = 0; i < 10; i++) {
                    int v = buf.sacar();
                    synchronized (lockSuma) {        // protege la suma
                        sumaTotal += v;
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread[] hilos = { new Thread(productor), new Thread(productor),
                new Thread(consumidor), new Thread(consumidor) };
        for (Thread t : hilos) t.start();
        for (Thread t : hilos) t.join();

        System.out.println("Suma total = " + sumaTotal + " (esperado 110)");
    }
}