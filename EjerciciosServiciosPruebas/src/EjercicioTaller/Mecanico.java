package EjercicioTaller;

class Mecanico extends Thread {
    private Taller taller;

    public Mecanico(String nombre, Taller taller) {
        super(nombre);
        this.taller = taller;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String coche = taller.cogerCoche(getName());
                if (coche == null) {
                    break; // No quedan coches y el taller ha cerrado
                }
                // Tiempo de reparación (fuera del bloque synchronized para que el otro mecánico pueda trabajar)
                Thread.sleep(2000);
                System.out.println("   [LISTO] " + getName() + " terminó con " + coche);
            }
            System.out.println(">>> " + getName() + " termina su turno.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
