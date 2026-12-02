package EjercicioPuenteCoche;

// Hilo Coche
class Coche extends Thread {
    private Puente puente;

    public Coche(String nombre, Puente puente) {
        super(nombre);
        this.puente = puente;
    }

    @Override
    public void run() {
        System.out.println(getName() + " llega al puente y espera.");
        puente.cruzar(getName());
    }
}
