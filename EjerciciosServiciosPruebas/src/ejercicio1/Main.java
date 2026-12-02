package ejercicio1;

public class Main {
    public static void main(String[] args) {

        Thread conejo = new Thread(new Animal("Conejo", 1000)); // 1 milisegundo, 1 segundo por metro (llega mucho antes)
        Thread tortuga = new Thread(new Animal("Tortuga", 5000)); // 5 milisegundos, 5 segundos por metro

        conejo.start();
        tortuga.start();

        try {
            conejo.join();
            tortuga.join();

        } catch (InterruptedException e) {
            System.out.println("La carrera no ha podido terminarse.");
        }

        System.out.println("Carrera finalizada, ganador: " + conejo.getName());
    }
}