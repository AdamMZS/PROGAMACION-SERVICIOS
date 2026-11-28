void main() {
    Ascensor ascensor=new Ascensor();
    Usuario u1 = new Usuario( 0, 3, ascensor);
    Usuario u2 = new Usuario( 5, 1, ascensor);
    Usuario u3 = new Usuario( 2, 4, ascensor);
    ascensor.start();
    u1.start();
    u2.start();
    u3.start();
}