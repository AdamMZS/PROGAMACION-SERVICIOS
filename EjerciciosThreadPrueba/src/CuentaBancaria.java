public class CuentaBancaria {
    private int saldo=100;
    public synchronized void retirarDinero(String persona, int cantidad){
        if (saldo>=cantidad){
            System.out.println(persona+" va a retirar:"+cantidad+"de euros");
            try{
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            saldo-=cantidad;
            System.out.println("ha retirado+"+cantidad+"$ saldo restante:"+saldo);
        }else
            System.out.println("No puedes retirar mas de:"+saldo);
    }
}
