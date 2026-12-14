public class Validacionusuario {
    public static void main(String[] args) {
        String usuarioRegistrado = "aprendiz";
        String usuarioIngresado = "Aprendiz";

        System.out.println(usuarioRegistrado.equals(usuarioIngresado));
        System.out.println(usuarioRegistrado.equalsIgnoreCase(usuarioIngresado));
          
    // ¿Que diferencia observaste? la unica diferencia que se observa es como el equals y el equalsignorecase, el primero no ignora las mayusculas o minusculs y el segundo ignora las mayuslas y minusculas
    }
}
