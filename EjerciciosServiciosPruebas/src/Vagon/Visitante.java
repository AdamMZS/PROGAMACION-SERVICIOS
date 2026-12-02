package Vagon;

class Visitante extends Thread {
    private Vagon vagon;
    private int peso;

    public Visitante(String nombre, int peso, Vagon vagon) {
        super(nombre);
        this.peso = peso;
        this.vagon = vagon;
    }

    @Override
    public void run() {
        try {
            vagon.subir(getName(), peso);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
