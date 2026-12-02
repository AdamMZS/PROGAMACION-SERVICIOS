package EjercicioTaller;

import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Taller taller = new Taller();

        // Arrancamos 2 mecánicos
        Mecanico m1 = new Mecanico("Mecánico 1", taller);
        Mecanico m2 = new Mecanico("Mecánico 2", taller);
        m1.start();
        m2.start();

        // Llegan 10 coches al taller
        Random random = new Random();
        for (int i = 1; i <= 10; i++) {
            Thread.sleep(500 + random.nextInt(800)); // Llegan más rápido de lo que se reparan
            taller.entrarCoche("Coche-" + i);
        }

        // Ya no van a llegar más coches
        taller.cerrarTaller();

        // Esperamos a que ambos mecánicos acaben su trabajo antes de cerrar main
        m1.join();
        m2.join();
        System.out.println("=== TODOS LOS COCHES REPARADOS. TALLER CERRADO ===");
    }
}

