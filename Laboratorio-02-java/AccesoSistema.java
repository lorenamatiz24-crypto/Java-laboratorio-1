import java.util.Scanner;

public class AccesoSistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuarioCorrecto = "admin";
        String claveCorrecta = "java21";

        System.out.println("Ingrese su usuario: ");
        String usuarioIngresado = scanner.nextLine();

        System.out.println("Ingrese su contraseña: ");
        String claveIngresada = scanner.nextLine();

        if (usuarioIngresado.equals(usuarioCorrecto) && claveIngresada.equals(claveCorrecta)) {
            System.out.println("Acceso Exitoso. Bienvenido " + usuarioCorrecto);
        } else {
            System.out.println("Contraseña o usuario incorrecto.");
        }

        scanner.close();
    }
}
