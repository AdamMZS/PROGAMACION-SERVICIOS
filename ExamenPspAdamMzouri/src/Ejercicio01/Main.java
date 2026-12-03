package Ejercicio01;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Tortuga tortuga = new Tortuga();
        Conejo conejo = new Conejo();
        tortuga.start();
        conejo.start();
        conejo.join();
        tortuga.join();
    }
}
