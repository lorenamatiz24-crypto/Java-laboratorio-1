public class Termometro {
    double temperaturaCelsius;

    public Termometro(double temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    void mostrarCelsius() {
        System.out.println("Celsius: "+temperaturaCelsius + "°C");
    }

    void convertirAFarenheit() {
        System.out.println((temperaturaCelsius * 9 / 5) + 32 + "°F");
    }
}
