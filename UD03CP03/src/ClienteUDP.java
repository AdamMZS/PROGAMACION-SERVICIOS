import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Set;

public class ClienteUDP {
    static void main() {
        final int PUERTO=7070;
        final String HOST="localhost";
        final Set<String> COMANDOS_ADMITIDOS = Set.of("TIME", "RAM", "PING");
        try (DatagramSocket socket=new DatagramSocket();
             BufferedReader teclado=new BufferedReader(new InputStreamReader(System.in));)
        {
        InetAddress inet=InetAddress.getByName(HOST);
        byte[] buffer=new byte[1024];
        String linea;
        String respuesta="";
            System.out.println("Escriba los comandos(TIME, RAM, O PING)");
            while((linea=teclado.readLine())!=null){
                linea=linea.trim().toUpperCase();
                if (linea.isEmpty()){
                    continue;
                }
                if (linea.equals("SALIR")) {
                    System.out.println("Cerrando cliente...");
                    break; // Al salir del bucle, el try-with-resources cierra el socket automáticamente
                }
                if (!COMANDOS_ADMITIDOS.contains(linea)) {
                    System.out.println("Comando no admitido: '" + linea + "'. Use TIME, RAM, PING o SALIR.");
                    continue;
                }
                byte[] data=linea.getBytes();
                //enviar la peticion
                DatagramPacket paqueteEnvio=new DatagramPacket(data,data.length,inet,PUERTO);
                socket.send(paqueteEnvio);
                //recibir la respuesta
                DatagramPacket paqueteRecibo=new DatagramPacket(buffer,buffer.length);
                socket.receive(paqueteRecibo);
                String respuestaServidor= new String(paqueteRecibo.getData(),0,paqueteRecibo.getLength());
                System.out.println("Servidor responde:"+respuestaServidor);
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
