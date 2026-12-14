public class Main {
    public static void main(String[] args) {
        Termometro termometro1 = new Termometro(0);
        Termometro termometro2 = new Termometro(25);

        termometro1.mostrarCelsius();
        termometro1.convertirAFarenheit();

        termometro2.mostrarCelsius();
        termometro2.convertirAFarenheit();
    }    
}
