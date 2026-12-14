public class Main {
    public static void main(String[] args) {
        Producto primero = new Producto("Teclado", 85000, 3);
        Producto segundo = new Producto("Mouse", 45000, 7);
        Producto tercero = new Producto("TV", 700000, 12);

        //¿por  qué ese codigo ya no funciona? RTA: El codigo no funciona ya que al ser un constructor, es necesario que tenga los valores con información y no vacio, ya que generara error y no se ejecutara correctamente.

        primero.mostrarDetalle();
        System.out.println("Subtotal: $" + primero.calcularSubtotal());

        segundo.mostrarDetalle();
        System.out.println("Subtotal: $" + segundo.calcularSubtotal());

        tercero.mostrarDetalle();
        System.out.println("Subtotal: $" + tercero.calcularSubtotal());
    }
}