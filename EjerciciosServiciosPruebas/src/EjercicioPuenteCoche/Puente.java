package EjercicioPuenteCoche;
import java.util.Random;

// Recurso compartido
class Puente {
    // Al ser synchronized, solo un hilo puede ejecutar este método a la vez
    public synchronized void cruzar(String nombreCoche) {
        System.out.println("-> " + nombreCoche + " entra al puente.");
        try {
            // Simula el tiempo que tarda en cruzar (1 a 2 segundos)
            Thread.sleep(1000 + new Random().nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("<- " + nombreCoche + " ha salido del puente.");
    }
}


