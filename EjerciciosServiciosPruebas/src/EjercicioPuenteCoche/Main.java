package EjercicioPuenteCoche;
import EjercicioPuenteCoche.Coche;
import EjercicioPuenteCoche.Puente;

public class Main {
    public static void main(String[] args) {
        Puente puente = new Puente();

        for (int i = 1; i <= 5; i++) {
            new Coche("Coche " + i, puente).start();
        }
    }
}