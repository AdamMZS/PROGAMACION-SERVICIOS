import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.time.Instant;

public class ServidorMetricasUDP {

    static void main() {
        final int PUERTO=7070;
        try(DatagramSocket socket = new DatagramSocket(PUERTO)) {
            System.out.println("Servidor Metricas UDP escuchando datagramas en puerto: "+PUERTO);
            byte[] buffer = new byte[1024];
            while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);
            String payload = new String(packet.getData(), 0, packet.getLength()).trim();
            String respuesta= switch (payload){
                case "TIME"-> Instant.now().toString();
                case "RAM"-> {
                    long libre = Runtime.getRuntime().freeMemory();
                    long total = Runtime.getRuntime().totalMemory();
                    yield "Libre:"+libre + "| Total:"+total;
                }
                case "PING"-> "PONG";
                default -> "ERROR, comando invalido";
            };
            //Envolver la respuesta en bytes y enviarlo
            byte[] resp = respuesta.getBytes();
            DatagramPacket respuestaPacket = new DatagramPacket(resp, resp.length, packet.getAddress(), packet.getPort());
            socket.send(respuestaPacket);
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
