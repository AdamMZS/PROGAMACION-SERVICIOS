package Ejercicio01;

public class Tortuga extends Thread {
    private int recorrido;
    final int recorridoFinal=10;
    public Tortuga() {
        this.recorrido=0;
    }
    public void avanzar() {
        recorrido=recorrido+1;
    }
    @Override
    public void run() {
        try {
            for (int i=recorrido;i<=recorridoFinal;i++) {
                System.out.println("Tortuga: Metro "+recorrido);
                Thread.sleep(5000);
                avanzar();
            }


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
