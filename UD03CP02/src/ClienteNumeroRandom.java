import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class ClienteNumeroRandom {
    public ClienteNumeroRandom(){
        try (Socket cliente=new Socket("localhost",5000);
             BufferedReader br=new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter pw=new PrintWriter(cliente.getOutputStream(),true)){
             BufferedReader teclado=new BufferedReader(new InputStreamReader(System.in));

             String respuesta="";
             while (!respuesta.startsWith("HAS ADIVINADO")){
                 System.out.println(br.readLine());
                 String numero=teclado.readLine();
                 pw.println(numero);
                 respuesta= br.readLine();
                 System.out.println(respuesta);
             }
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void main() {
        new ClienteNumeroRandom();
    }
}
