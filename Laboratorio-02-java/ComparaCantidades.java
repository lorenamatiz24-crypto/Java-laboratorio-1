public class ComparaCantidades {
    public static void main(String[] args) {
        int inventario = 12;
        int cantidadSolicitada = 8;


        boolean haySuficienteInventario = inventario >= cantidadSolicitada;
        boolean cantidadIgual = cantidadSolicitada == inventario;
        boolean cantidadMayor = cantidadSolicitada > inventario;
        System.out.println("¿Hay suficiente inventario? " + haySuficienteInventario);
        System.out.println("¿La cantidad solicitada es igual al inventario? " + cantidadIgual);
        System.out.println("¿La cantidad solicitada es mayor que el inventario? " + cantidadMayor );
    }
}
