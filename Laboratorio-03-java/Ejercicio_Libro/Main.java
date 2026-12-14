public class Main {
    public static void main(String[] args) {
        Libro primero = new Libro();
        Libro segundo = new Libro();

        primero.titulo = "Tarzan";
        primero.autor = "Edgar Rice";
        primero.paginas = 400;

        primero.mostrarFicha();

        System.out.println("===========================");

        segundo.titulo = "Pokemon";
        segundo.autor = "Satoshi";
        segundo.paginas = 40;

        segundo.mostrarFicha();
    } 
}
