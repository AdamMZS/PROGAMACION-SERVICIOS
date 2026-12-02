package Vagon;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int totalVisitantes = 10;
        Vagon vagon = new Vagon(totalVisitantes);
        Random r = new Random();

        for (int i = 1; i <= totalVisitantes; i++) {
            int pesoAleatorio = 50 + r.nextInt(46); // Entre 50 y 95 kg
            new Visitante("Visitante-" + i, pesoAleatorio, vagon).start();
        }
    }
}
