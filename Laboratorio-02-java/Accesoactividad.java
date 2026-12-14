public class Accesoactividad {
    public static void main(String[] args) {
        int edad = 17;
        boolean acompanado = true;

        boolean resultado1 = edad >= 18;
        boolean resultado2 = edad >= 18 || acompanado;
        boolean resultado3 = edad >= 18 && acompanado;
        boolean resultado4 = !acompanado;

        System.out.println(resultado1);
        System.out.println(resultado2);
        System.out.println(resultado3);
        System.out.println(resultado4);
        
        System.out.println("los resultados podrian ser: false, true, true, false");
        System.out.println("=====================================================");

        int edad2 = 20;
        boolean inscripcionActiva = true;
        boolean documentoPresentado = true;

        boolean resultado5 = edad2 >= 18;
        boolean resultado6 = inscripcionActiva && documentoPresentado;
        boolean resultado7 = edad2 >= 18 && inscripcionActiva && documentoPresentado;

        System.out.println(resultado5);
        System.out.println(resultado6);
        System.out.println(resultado7);
    }
}
