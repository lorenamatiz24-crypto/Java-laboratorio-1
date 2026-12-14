import java.util.Scanner;

public class RepetirHastaCero{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un numero (ingrese cero para terminar)");
        int numero = scanner.nextInt();

        while(numero != 0){
            System.out.println("Ha ingresado el numero: " + numero);
            System.out.println("Ingrese otro numero: ");
            numero = scanner.nextInt();
        }
        scanner.close();
    }
}