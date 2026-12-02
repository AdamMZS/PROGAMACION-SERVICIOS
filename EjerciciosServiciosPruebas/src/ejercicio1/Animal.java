package ejercicio1;

public class Animal implements Runnable {
    private String nombre;
    private int sgsMetro;
    private int lineaMeta = 10;

    public Animal(String nombre, int sgsMetro) {
        this.nombre = nombre;
        this.sgsMetro = sgsMetro;
    }

    @Override
    public synchronized void run() {
        for (int i = 0; i <= lineaMeta; i++) {
            System.out.println(nombre + ": Metro " + i);
            try {
                Thread.sleep(sgsMetro);
            } catch (InterruptedException e) {
                System.out.println(nombre + " paró.");
                return;
            }
        }
    }

    // En este metodo run, si queremos que el conejo empiece solo cuando la tortuga llegue a la meta,
    // comprobaría primero la identidad del animal con un if sencillo y que tortuga fin no se haya cumplido.

    // Ese booleano sería algo así como private boolean tortugaFin = false.

    /* if (nombre.equals("Conejo") && !tortugaFin) {
            synchronized (Animal.class) {
                Animal.class.wait();  // El conejo espera a que la tortuga termine
            }
        }
        Thread.sleep(sgsMetro);
     */

    /*  Si es la tortuga y llega a la meta, avisa al conejo para que empiece
        if (nombre.equals("Tortuga") && i == lineaMeta) {
            synchronized (Animal.class) {
                tortugaFin = true;
                Animal.class.notify();  // Notifica al conejo que puede comenzar, esto lo marcaría
            }
        }
        */

}

