package Ejercicio03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteTcpReservas {
    private static final int PUERTO = 6700;

    public ClienteTcpReservas() {
        try (Socket cliente = new Socket("localhost", PUERTO);
             BufferedReader br = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter pw = new PrintWriter(cliente.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Conectado a localhost:" + PUERTO);
            System.out.println(br.readLine());

            String comando;
            while ((comando = teclado.readLine()) != null) {
                pw.println(comando);
                String respuesta = br.readLine();
                if (respuesta == null) {
                    System.out.println("El servidor ha cerrado la conexión.");
                    break;
                }

                System.out.println(respuesta);
                if (comando.trim().equalsIgnoreCase("SALIR")) {
                    break;
                }

                String menu = br.readLine();
                if (menu == null) {
                    System.out.println("El servidor ha cerrado la conexión.");
                    break;
                }
                System.out.println(menu);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void main(String[] args) {
        new ClienteTcpReservas();
    }
}
