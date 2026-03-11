package programa;

import java.util.Scanner;

/**
 *
 * @author Maro
 */
public class Codigo {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nombre;
        double compra1, compra2, compra3, total, promedio;

        System.out.print("Ingrese el nombre del Cliente: ");
        nombre = entrada.nextLine();

        System.out.print("Ingrese compra 1: S/");
        compra1 = entrada.nextDouble();

        System.out.print("Ingrese compra 2: S/");
        compra2 = entrada.nextDouble();

        System.out.print("Ingrese compra 3: S/");
        compra3 = entrada.nextDouble();

        total = compra1 + compra2 + compra3;
        promedio = total / 3;

        System.out.println("\nCliente: " + nombre);
        
        //Cambios para github y jenkins
        System.out.println("\nCOMPRAS:");
        System.out.println("==================\n");
        
        System.out.println("Compra 1: S/" + compra1);
        System.out.println("Compra 2: S/" + compra2);
        System.out.println("Compra 3: S/" + compra3);
        System.out.println("\nTotal Compras: S/" + total);
        System.out.println("Promedio: S/" + promedio);
    }
}
