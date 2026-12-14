import java.util.Scanner;

public class AcumuladorInteractivo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un numero para añadir a la sumatoria (Ingrese cero para terminar)");
        int numero = scanner.nextInt();
        int sumatoria = 0;

        while(num != 0){
            sumatoria += numero;
            System.out.println("Valor: " + numero);
            System.out.println("Acumulado: " + sumatoria);

            num = scanner.nextInt();
        }

        System.out.println("Sumatoria final: " + sumatoria);

        scanner.close();
    }
}