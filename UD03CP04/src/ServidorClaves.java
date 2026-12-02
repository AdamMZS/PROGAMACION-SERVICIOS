import java.io.*;
import java.net.*;
import java.util.Random;
public class ServidorClaves {
    final int PUERTO = 5100;

    public ServidorClaves() {
        try (ServerSocket ss = new ServerSocket(PUERTO)) {
            System.out.println("Servidor eschando en el puerto:" + PUERTO);
            try (Socket s = ss.accept();
                 BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
                 PrintWriter pw = new PrintWriter(s.getOutputStream(), true)) {
                String linea;
                String contrasenha;
                String respuesta;
                int longitud = 0;
                String menu = ("1.Evaluar Contrasenha |2.Generar Contrasenha |3.Salir");
                char[] caracteres = new char[]
                        {
                                '!', '"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/',
                                ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_', '`', '{', '|', '}', '~'
                        };
                char[] letras = new char[]{
                        'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
                        'n', 'ñ', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
                        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
                        'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
                };
                char[] numeros = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
                pw.println(menu);
                while ((linea = br.readLine()) != null) {
                    switch (linea) {
                        case "1": {

                            pw.println("Introduce la contrasenha a evaluar");
                            contrasenha = br.readLine();
                            if (contrasenha == null) {
                                break;
                            }

                            boolean tieneEspecial = false;
                            boolean tieneNumero = false;
                            for (int i = 0; i < contrasenha.length(); i++) {
                                char c = contrasenha.charAt(i);
                                if (Character.isDigit(c)) {
                                    tieneNumero = true;
                                } else {
                                    for (char caracter : caracteres) {
                                        if (c == caracter) {
                                            tieneEspecial = true;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (contrasenha.length() < 6) {
                                respuesta = "DEBIL";
                                pw.println(respuesta);

                            } else if (tieneNumero && tieneEspecial) {
                                respuesta = "FUERTE";
                                pw.println(respuesta);

                            } else {
                                respuesta = "MEDIA";
                                pw.println(respuesta);
                            }
                            break;
                        }
                        case "2": {
                            while (longitud < 8 || longitud > 32) {
                                pw.println("De cuanto quieres generar la contrasenha(8-32)");
                                String entrada = br.readLine();
                                if (entrada == null) {
                                    break;
                                }
                                try {
                                    longitud = Integer.parseInt(entrada);

                                } catch (NumberFormatException e) {
                                    longitud = 0;
                                }

                            }
                            if (longitud == 0) break;
                            String todos = new String(letras) + new String(numeros) + new String(caracteres);
                            Random random = new Random();
                            char[] passGenerada = new char[longitud];
                            passGenerada[0] = letras[random.nextInt(letras.length)];
                            passGenerada[1] = numeros[random.nextInt(numeros.length)];
                            passGenerada[2] = caracteres[random.nextInt(caracteres.length)];
                            for (int i = 3; i < longitud; i++) {
                                passGenerada[i] = todos.charAt(random.nextInt(todos.length()));
                            }
                            for (int i = longitud - 1; i > 0; i--) {
                                int j = random.nextInt(i + 1);
                                char temp = passGenerada[i];
                                passGenerada[i] = passGenerada[j];
                                passGenerada[j] = temp;
                            }
                            String contrasenhaFinal = new String(passGenerada);
                            pw.println("Respuesta:" + contrasenhaFinal);
                            break;
                        }
                        case "3": {
                            pw.println("ADIOS");
                            return;
                        }
                    default: {
                        pw.println("Opcion no valida");
                    }
                    }

                    pw.println(menu);
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Cliente desconectado");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void main(String[] args) {
        new ServidorClaves();
    }
}

