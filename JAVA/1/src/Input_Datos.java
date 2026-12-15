import java.util.Scanner;

public class Input_Datos {
    public static void main(String[] args) {
        String nombre;
        int edad;

        //ingreso de datos
        Scanner entrada = new Scanner(System.in);
        System.out.println("Escribe tu nombre...");
        nombre = entrada.next();
        System.out.println("Escribe tu edad...");
        edad = entrada.nextInt();

        //salida de datos
        System.out.println("Nombre: "+ nombre);
        System.out.println("Edad: "+ edad);
    }
}

