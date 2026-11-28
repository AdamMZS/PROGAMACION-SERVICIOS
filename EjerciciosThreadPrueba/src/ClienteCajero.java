public class ClienteCajero extends  Thread{
    private CuentaBancaria cuenta;
    private String nombre;
    public ClienteCajero(CuentaBancaria cuenta,String nombre){
        this.cuenta=cuenta;
        this.nombre=nombre;
    }
    @Override
    public void run(){
        cuenta.retirarDinero(nombre,80);
    }
}
