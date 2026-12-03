package Ejercicio01;


public class Conejo extends Thread {
    private int recorrido;
    final int recorridoFinal=10;
    public Conejo() {
        this.recorrido=0;
    }
    public void avanzar() {
    recorrido=recorrido+1;
    }

    @Override
    public void run() {
        try{
            for (int i=recorrido;i<=recorridoFinal;i++) {
                System.out.println("Conejo: Metro "+recorrido);
                Thread.sleep(1000);
                avanzar();
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
//carrera de conejo y tortuga son 10 metros el conejo cada 1 segundo da un paso y la tortuga cada 5
