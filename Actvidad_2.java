//--------------------------------------------------------------------------------------
//ACTIVIDAD 2
import java.util.Scanner;
public class Actvidad_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name_select = "Santiago";

        System.out.println("Ingrese el nombre correcto: ");
        String name_registration = scanner.nextLine();
        
        if (name_registration.equalsIgnoreCase(name_select)){
            System.err.println("Bienvenido " + name_select);
        } else if (name_registration.trim().isEmpty()) {
            System.out.println("Nombre desconocido... Entrada invalida");
        } else {
            System.out.println("El nombre " + name_registration + " es desconocido... Entrada invalida");
        }
        scanner.close();

//--------------------------------------------------------------------------------------
int[] even_numbers = new int[50];
        int indice = 0;
        for (int i = 2; i <= 100; i++) {
            if (i % 2 == 0) {
                even_numbers [indice] = i;
                indice ++;
            }
        }
        System.out.println("Números pares guardados:");
        for (int L = 0; L < even_numbers.length; L++) {
            System.out.println(even_numbers[L] + (L < even_numbers.length - 1 ? "" : ""));
            if ((L + 1) % 10 == 0) {
                System.out.println();
            }
        }
    }
}