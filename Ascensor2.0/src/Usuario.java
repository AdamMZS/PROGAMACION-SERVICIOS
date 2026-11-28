public class Usuario extends Thread{
    private  static long idUsuario;
    private int pisoOrigen;
    private int pisoDestino;
    private Ascensor ascensor;
    public Usuario(int pisoOrigen,int pisoDestino, Ascensor ascensor){
        this.pisoDestino=pisoDestino;
        this.pisoOrigen=pisoOrigen;
        idUsuario++;
        this.ascensor=ascensor;
    }

    public int getPisoOrigen() {
        return pisoOrigen;
    }

    public int getPisoDestino() {
        return pisoDestino;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    @Override
    public void run() {
        try{
            ascensor.subir(this);
            ascensor.bajar(this);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
