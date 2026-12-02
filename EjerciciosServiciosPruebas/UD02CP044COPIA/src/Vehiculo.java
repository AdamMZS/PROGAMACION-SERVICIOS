import java.util.Random;

public class Vehiculo extends Thread {
    private String nombre;
    Pistas pistas;
    public Vehiculo(String nombre, Pistas pistas) {
        this.nombre = nombre;
        this.pistas = pistas;
    }
    public void run() {
        try{
            int pista=pistas.ocuparPistas();
            System.out.println(nombre+" ocupando Pista "+pista+" ocupada");
            Random rand=new Random();
            double numero=rand.nextDouble(4)+2;
            Thread.sleep((long)(numero*1000));
            pistas.liberaPistas(pista);
            System.out.printf("%s completó la prueba en %.2f segundos%n", nombre, numero);
            System.out.println(nombre+" liberando Pista "+pista);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
