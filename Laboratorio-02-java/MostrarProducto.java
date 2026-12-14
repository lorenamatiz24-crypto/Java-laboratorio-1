public class MostrarProducto {
    public static void main(String[] args) {
        mostrarProducto("Monitor", 300000.0);
        mostrarProducto("Mouse", 120000.0);
    }

    static void mostrarProducto(String nombre, double precio) {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: " + precio);
    }
}
