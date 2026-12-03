package Ejercicio03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ServidorTcpReservas {
    private static final int PUERTO = 6700;
    private static final int NUM_ASIENTOS = 10;
    boolean[] asientos = new boolean[NUM_ASIENTOS + 1];

    public ServidorTcpReservas() {


        try (ServerSocket ss = new ServerSocket(PUERTO)) {
            System.out.println("Servidor de reservas iniciado en el puerto " + PUERTO + "...");
            String menu=("COMANDOS: LIBRES| RESERVAR <num> | SALIR");
            try(Socket s=ss.accept();
                BufferedReader br=new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter pw=new PrintWriter(s.getOutputStream(),true)){
                System.out.println("Cliente conectado");
                String comando ="";
                pw.println(menu);
                while ((comando = br.readLine()) != null) {
                    comando = comando.trim();
                    if (comando.equalsIgnoreCase("SALIR")) {
                        pw.println("Conexion cerrada. Hasta luego.");
                        break;
                    } else if (comando.equalsIgnoreCase("LIBRES")) {
                        List<Integer> libres = new ArrayList<>();
                        for (int i = 1; i <= NUM_ASIENTOS; i++) {
                            if (!asientos[i]) {
                                libres.add(i);
                            }
                        }
                        if (libres.isEmpty()) {
                            pw.println("No hay asientos disponibles.");
                        } else {
                            pw.println("Asientos libres: " + libres);
                        }
                    } else if (comando.toUpperCase().startsWith("RESERVAR")) {
                        String[] res = comando.split("\\s+");
                        if (res.length != 2 || !res[0].equalsIgnoreCase("RESERVAR")) {
                            pw.println("ERROR: Formato incorrecto. Uso: RESERVAR <num>");
                            continue;
                        }
                        try {
                            int numeroAsiento = Integer.parseInt(res[1]);
                            if (numeroAsiento < 1 || numeroAsiento > NUM_ASIENTOS) {
                                pw.println("ERROR: El número de asiento debe estar entre 1 y " + NUM_ASIENTOS + ".");
                            } else if (asientos[numeroAsiento]) {
                                pw.println("ERROR: El asiento " + numeroAsiento + " ya está ocupado.");
                            } else {
                                asientos[numeroAsiento] = true;
                                pw.println("Asiento " + numeroAsiento + " reservado correctamente.");
                            }
                        } catch (NumberFormatException e) {
                            pw.println("ERROR: Debes indicar un número de asiento válido.");
                        }
                    } else {
                        pw.println("ERROR: Comando no reconocido. Usa LIBRES, RESERVAR <num> o SALIR.");
                    }
                    pw.println(menu);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        new ServidorTcpReservas();
    }
}