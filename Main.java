import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Bienvenida a Itza Store ");
        System.out.println("Vamos a registrar un labial y una base de maquillaje.\n");

        // Registrar Labial
        System.out.println("=== Registro de Labial ===");
        System.out.print("Nombre del producto: ");
        String nombreL = sc.nextLine();
        System.out.print("Marca: ");
        String marcaL = sc.nextLine();
        System.out.print("Precio: ");
        double precioL = sc.nextDouble();
        sc.nextLine(); // limpiar buffer
        System.out.print("Color: ");
        String color = sc.nextLine();
        System.out.print("Tipo (mate, gloss, cremoso): ");
        String tipo = sc.nextLine();

        Labial labial = new Labial(nombreL, marcaL, precioL, color, tipo);

        // Registrar Base
        System.out.println("\n=== Registro de Base ===");
        System.out.print("Nombre del producto: ");
        String nombreB = sc.nextLine();
        System.out.print("Marca: ");
        String marcaB = sc.nextLine();
        System.out.print("Precio: ");
        double precioB = sc.nextDouble();
        sc.nextLine();
        System.out.print("Tono: ");
        String tono = sc.nextLine();
        System.out.print("Cobertura (ligera, media, alta): ");
        String cobertura = sc.nextLine();

        Base base = new Base(nombreB, marcaB, precioB, tono, cobertura);

        // Mostrar información
        System.out.println("\n --- Catálogo de Productos --- ");
        System.out.println("\nLABIAL:");
        labial.mostrarInfo();
        labial.describirLabial();

        System.out.println("\nBASE:");
        base.mostrarInfo();
        base.describirBase();
    }
}
