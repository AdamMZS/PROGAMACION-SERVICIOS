void main() {
    CuentaBancaria cuentaCompartida=new CuentaBancaria();
    ClienteCajero h1=new ClienteCajero(cuentaCompartida,"Luis");
    ClienteCajero h2=new ClienteCajero(cuentaCompartida,"Adam");
    h1.start();
    h2.start();
}