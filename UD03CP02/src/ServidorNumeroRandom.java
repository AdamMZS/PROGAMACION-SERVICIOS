import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorNumeroRandom {
    final int PUERTO=5000;

    public ServidorNumeroRandom() {
        try (ServerSocket ss = new ServerSocket(PUERTO)){
            System.out.println("Servidor esperando en:"+PUERTO);
            try(Socket s=ss.accept();
                BufferedReader br=new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter pw=new PrintWriter(s.getOutputStream(),true)){
                 Random aleatorio=new Random();
                 int numero=aleatorio.nextInt(100)+1;
                 int numeroUsuario = 0;
                 int intentos=0;
                System.out.println("El numero es:"+numero);
                 while (numeroUsuario!=numero){
                     pw.println("Escriba un numero del 1 al 100");
                     numeroUsuario= Integer.parseInt(br.readLine());
                     intentos++;
                     if (numeroUsuario<numero){
                         pw.println("MAYOR");
                     }else if(numeroUsuario>numero){
                         pw.println("MENOR");
                     }else{
                         pw.println("HAS ADIVINADO en:"+intentos+" intentos");
                     }
                 }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    static void main() {
        new ServidorNumeroRandom();
    }
}
