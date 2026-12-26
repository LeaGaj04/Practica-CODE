import java.util.Scanner;

public class Bucle_While {
    public static void main(String[] args) {
        int f = 1;

        Scanner entrada = new Scanner(System.in);

        //bucle while
        /* while (f <= 5){
            System.out.println(f);
            if (f==5){
                System.out.println("vuelta numero: " + f);
            }

            f++;

        }

        //tabla de multiplicar
        int valor;
        System.out.println("Ingrese tabla a consultar: ");
        valor = entrada.nextInt();

        while(f <= 10){
            System.out.println(valor + "X" + f + "=" + valor*f);
            f++;

        }
        System.out.println("Fin del Bucle"); */

        //control de login de usuario
        final String username = "hsimpson";
        final String password = "abc123";
        boolean acceso = false;

        while (!acceso){
            System.out.println("ingrese su suario: ");
            String usuario = entrada.next();
            System.out.println("Ingrese su contraseña: ");
            String clave = entrada.next();

            if(username.equals(usuario) && password.equals(clave)){
                System.out.println("Acceso correcto");
                acceso = true;
            }else{
                System.out.println("Error: Usuario / Contraseña incorrectos" + " " + "Intente denuevo.. ");
            }
        }
        System.out.println("Fin de bucle");

    }
}
