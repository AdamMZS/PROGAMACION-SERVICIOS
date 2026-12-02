package Vagon;

import java.util.Random;

class Vagon {
    private final int MAX_PERSONAS = 4;
    private final int MAX_PESO = 300;

    private int personasActuales = 0;
    private int pesoActual = 0;
    private boolean enMarcha = false;
    private int visitantesRestantes;

    public Vagon(int totalVisitantes) {
        this.visitantesRestantes = totalVisitantes;
    }

    public synchronized void subir(String nombre, int peso) throws InterruptedException {
        // Espera si el vagón está viajando, si está lleno, o si su peso hace que se pase de 300kg
        while (enMarcha || personasActuales == MAX_PERSONAS || (pesoActual + peso > MAX_PESO)) {
            // Caso límite: si es el único que queda en el parque y no cabe por peso con los que hay,
            // espera a que los que están dentro hagan su viaje y bajen.
            wait();
        }

        personasActuales++;
        pesoActual += peso;
        visitantesRestantes--;
        System.out.println("[SUBE] " + nombre + " (" + peso + "kg) -> Vagón: " + personasActuales + "/4 personas | " + pesoActual + "/300 kg");

        // Arranca si se llenan las 4 plazas, o si ya no queda nadie más en el parque esperando
        if (personasActuales == MAX_PERSONAS || visitantesRestantes == 0) {
            iniciarViaje();
        } else {
            // Si aún no arranca, espera a que el vagón termine el viaje antes de bajar
            while (!enMarcha) {
                wait();
            }
        }
    }

    private void iniciarViaje() throws InterruptedException {
        enMarcha = true;
        notifyAll(); // Avisa a los compañeros del vagón que ya arrancamos
        System.out.println("\n>>> ¡VAGÓN EN MARCHA con " + personasActuales + " personas (" + pesoActual + " kg)! <<<");

        // Simulamos el viaje (en este problema el vagón no admite cambios mientras viaja)
        Thread.sleep(2000);

        System.out.println("<<< VIAJE TERMINADO. Bajan todos los pasajeros. >>>\n");
        personasActuales = 0;
        pesoActual = 0;
        enMarcha = false;

        // Despierta a todos los visitantes que estaban esperando fuera para el siguiente turno
        notifyAll();
    }
}
