import bibliotecas.Matematicas;
import bibliotecas.Texto;
import bibliotecas.Fechas;
import bibliotecas.Estadistica;

public class Main {
    public static void main(String[] args) {
        // Aquí puedes probar las funciones de las bibliotecas
        System.out.println("Suma: " + Matematicas.sumar(5, 3));
        System.out.println("Texto en mayúsculas: " + Texto.mayusculas("hola mundo"));
        System.out.println("Edad: " + Fechas.calcularEdad(java.time.LocalDate.of(1990, 1, 1)));
        int[] notas = Estadistica.generarNotas(10);
        System.out.println("Promedio de notas: " + Estadistica.promedio(notas));
    }
}

