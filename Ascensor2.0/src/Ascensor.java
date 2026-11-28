import java.util.LinkedList;

public class Ascensor extends Thread {
    private int pisoActual=0;
    private boolean usuarioDentro=false;
    LinkedList<Usuario> usuarios=new LinkedList<>();

    public synchronized void subir(Usuario u) throws InterruptedException {
        usuarios.add(u);
        System.out.println("Usuario:"+u.getIdUsuario()+" esperando en piso:"+u.getPisoOrigen());
        notifyAll();
        while(usuarios.peek()!=u||pisoActual!=u.getPisoOrigen()){
            wait();
        }
        usuarioDentro=true;
        System.out.println("Usuario:"+u.getIdUsuario()+" sube al ascensor");
        notifyAll();
    }
    public synchronized void bajar(Usuario u) throws InterruptedException {
        System.out.println("Usuario:"+u.getIdUsuario()+" en ascensor");
        notifyAll();
        while(pisoActual!=u.getPisoDestino()){
        wait();
        }
        System.out.println("Usuario:"+u.getIdUsuario()+" baja en piso"+pisoActual);
        usuarioDentro=false;
        usuarios.remove(0);
        notifyAll();
    }
    public void moverHasta(int pisoDestino) throws InterruptedException {
        while(pisoActual!=pisoDestino){
            if (pisoActual>pisoDestino){
                pisoActual--;
                System.out.println("Ascensor bajando , esta en el piso:"+pisoActual);
                notifyAll();
            } else if (pisoDestino>pisoActual) {
                pisoActual++;
                System.out.println("Ascensor subiendo , esta en el piso:"+pisoActual);
                notifyAll();
            }
        }
    }
    @Override
    public void run() {
        try{
            synchronized (this){
                while(usuarios.isEmpty()){
                   wait();
                }
                while (!usuarios.isEmpty()){
                    Usuario actual=usuarios.get(0);
                    moverHasta(actual.getPisoOrigen());
                    while (!usuarioDentro){
                        wait();
                    }
                    moverHasta(actual.getPisoDestino());
                    while (usuarioDentro) {
                        wait();
                    }
                }
                moverHasta(-1);
                System.out.println("Ascensor llegó a piso -1. Fin del programa.");
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}