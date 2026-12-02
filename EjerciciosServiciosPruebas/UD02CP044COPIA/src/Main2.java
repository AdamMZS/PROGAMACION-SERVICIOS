public class Main2 {
    public static void main(String[] args) {
        Buffer b = new Buffer();

        Thread productor = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    b.poner(i);
                    System.out.println("Produzco " + i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    int v = b.sacar();
                    System.out.println("Consumo " + v);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        productor.start();
        consumidor.start();
    }
}