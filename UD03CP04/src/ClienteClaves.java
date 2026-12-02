import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteClaves {

    public ClienteClaves(){
        try(Socket c=new Socket("localhost",5100);
            BufferedReader br=new BufferedReader(new InputStreamReader(c.getInputStream()));
            PrintWriter pw=new PrintWriter(c.getOutputStream(),true)){
            BufferedReader teclado=new BufferedReader(new InputStreamReader(System.in));
            String menu;
            while((menu=br.readLine())!=null){
                System.out.printf("%s\n",menu);
                System.out.print("Elige una opcion: ");
                int opcion = Integer.parseInt(teclado.readLine());
                pw.println(opcion);
                switch(opcion){
                    case 1:{
                        System.out.println(br.readLine());
                        String pass=teclado.readLine();
                        pw.println(pass);
                        break;
                    }
                    case 2:{
                        String mensajeServidor=br.readLine();
                        while(mensajeServidor!=null&&!mensajeServidor.contains("Respuesta")){
                            System.out.println(mensajeServidor);
                            String longitud=teclado.readLine();
                            pw.println(longitud);
                            mensajeServidor=br.readLine();
                        }
                        System.out.println(mensajeServidor);
                        break;
                    }
                    case 3: {
                        // Leemos "ADIOS" y salimos
                        System.out.println(br.readLine());
                        return;
                    }
                    default: {

                        break;
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args){
        new ClienteClaves();
    }
}