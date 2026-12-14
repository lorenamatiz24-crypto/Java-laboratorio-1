public class ClasificarNota {
    public static void main(String[] args) {
        double nota = 2.7;

        if (nota >= 4.5){
            System.out.println("Desempeño sobresaliente");
        } else if (nota >= 4.0) {
            System.out.println("Desempeño alto");
        } else if (nota >= 3.0) {
            System.out.println("Desempeño aprobatorio");
        } else {
            System.out.println("No aprobado");
        }
    }
}

//¿por qué comenzamos por la condición "nota >=4.5"? RTA: Se comienza con esa condición porque seria la nota mas alta, y seria la condicion que puede cumplirse o no, generando mas caminso.