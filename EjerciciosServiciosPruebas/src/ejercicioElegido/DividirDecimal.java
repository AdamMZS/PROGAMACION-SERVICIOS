package ejercicioElegido;

public class DividirDecimal implements Runnable {
    private int numero;
    private String binarioParcial;

    public DividirDecimal(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    @Override
    public void run() {
        binarioParcial = convertirDecimalABinario(numero);
    }

    private String convertirDecimalABinario(int numero) {
        if (numero == 0) {
            return "0";
        }
        String binario = "";
        while (numero > 0) {
            binario = (numero % 2) + binario;
            numero /= 2;
        }
        return binario;
    }


    public String getBinarioParcial() {
        return binarioParcial;
    }
}
