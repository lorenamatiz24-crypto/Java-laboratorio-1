public class CicloInfinito {
    public static void main(String[] args){
        int numero = 1;

        while (numero <= 5) {
            System.out.println(numero);
        }
    }
}

// ¿Qué variable controla el ciclo? RTA: numero.

// ¿Esa variable cambia? RTA: No cambia. Se mantiene igual ya que no hay un numero++ que llegue a cambiar el resultado.
// No cambia, este se mantiene igual porque no hay un numero++ que cambie el resultado.

// ¿La condición llegará a ser falsa? RTA: La condicion sera verdadera pero se creara un bucle infinito y imprimira el numero de manera indefinidamente.
// La condicion es verdadera. Pero se mantendra en bucle infinito y imprimira el numero de manera indefinidamente.