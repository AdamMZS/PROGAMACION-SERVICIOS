package EjercicioTaller;

import java.util.LinkedList;
import java.util.Queue;

class Taller {
    private final int CAPACIDAD_MAX = 3;
    private final Queue<String> patio = new LinkedList<>();
    private boolean cerrado = false;

    // Método llamado por el generador cuando llega un coche
    public synchronized void entrarCoche(String coche) throws InterruptedException {
        // SIEMPRE usar while (nunca if) para comprobar la condición de espera
        while (patio.size() == CAPACIDAD_MAX) {
            System.out.println("[PATIO LLENO] " + coche + " espera fuera...");
            wait();
        }

        patio.add(coche);
        System.out.println("[ENTRA] " + coche + " aparca en el patio. (Ocupación: " + patio.size() + "/" + CAPACIDAD_MAX + ")");

        // Avisamos a los mecánicos que puedan estar dormidos
        notifyAll();
    }

    // Método llamado por los mecánicos para coger un coche
    public synchronized String cogerCoche(String mecanico) throws InterruptedException {
        while (patio.isEmpty() && !cerrado) {
            System.out.println("   (" + mecanico + " espera porque no hay coches)");
            wait();
        }

        // Si el taller cerró y ya no quedan coches, devolvemos null para que el mecánico termine
        if (patio.isEmpty() && cerrado) {
            return null;
        }

        String coche = patio.poll();
        System.out.println("   [REPARANDO] " + mecanico + " coge a " + coche + ". (Plazas libres: " + (CAPACIDAD_MAX - patio.size()) + ")");

        // Avisamos por si había coches esperando para entrar al patio
        notifyAll();
        return coche;
    }

    public synchronized void cerrarTaller() {
        this.cerrado = true;
        notifyAll(); // Despierta a los mecánicos que estén esperando para que vean que ya cerró
    }
}
