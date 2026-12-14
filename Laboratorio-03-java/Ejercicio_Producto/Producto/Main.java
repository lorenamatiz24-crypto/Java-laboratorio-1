package Producto;
public class Main{
    public static void main(String[] args){
        Producto producto = new Producto();

        producto.nombre = "Teclado";
        producto.precio = 85000;
        producto.cantidad = 3;

        producto.mostrarDetalle();

        System.out.println("=======================");

        Producto segundo = new Producto();

        segundo.nombre = "Mouse";
        segundo.precio = 45000;
        segundo.cantidad = 7;

        segundo.mostrarDetalle();

        System.out.println("=======================");

        //¿cuantas clases definimos? RTA: Se define una sola clase que seria Producto.
        //¿Cuantos objetos creamos? RTA: Se crean dos objetos de la misma clase.
        //Si cambiamos segundo.cantidad, ¿cambiará tambien producto.cantidad? RTA: No cambiara, ya que es un atributo aparte de otro objeto.

        //System.out.println("Subtotal primero: $" + producto.calcularSubtotal());
        //System.out.println("Subtotal segundo: $" + segundo.calcularSubtotal());

        //Producto producto2 = null;
        //producto2.mostrarDetalle();

        //¿que ocurre cuando intentas llamar un metodo sobre una referencia null? RTA: Genera error ya que no puede haber un metodo con referencia NULL.
        System.out.println("NUEVOS PRODUCTOS");
        System.out.println("=======================");

        Producto producto2 = new Producto();

        producto2.nombre = "Monitor";
        producto2.precio = 90000;
        producto2.cantidad = 10;

        producto2.mostrarDetalle();

        System.out.println("=======================");

        Producto producto3 = new Producto();

        producto3.nombre = "Celular";
        producto3.precio = 1000000;
        producto3.cantidad = 4;

        producto3.mostrarDetalle();

        System.out.println("=======================");

        Producto producto4 = new Producto();

        producto4.nombre = "Reloj Digital";
        producto4.precio = 500000;
        producto4.cantidad = 8;

        producto4.mostrarDetalle();

        System.out.println("========================");

        double total = producto.calcularSubtotal() + segundo.calcularSubtotal() + producto2.calcularSubtotal() + producto3.calcularSubtotal() + producto4.calcularSubtotal();

        System.out.println(total);
    }
}