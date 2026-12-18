import java.util.Scanner;

public class Operadores {
    public static void main(String[] args) {
        int valor1, valor2, resultado;

        Scanner entrada = new Scanner(System.in);

        //Ingreso de datos
        System.out.println("Operemos con unos numeros");
        System.out.println("Ingrese valor 1: ");
        valor1 = entrada.nextInt();
        System.out.println("Ingrese valor 2: ");
        valor2 = entrada.nextInt();

        //Operacion suma
        resultado = valor1 + valor2;
        System.out.println("Resultado suma: " + resultado);

        //Operacion resta
        resultado = valor1 - valor2;
        System.out.println("Resultado resta: " + resultado);

        //Operacion multiplicacion
        resultado = valor1 * valor2;
        System.out.println("Resultado multiplicacion: " + resultado);

        //Operacion division
        resultado = valor1 / valor2;
        System.out.println("Resultado division: " + resultado);

        //Operacion residuo
        resultado = valor1 % valor2;
        System.out.println("Resultado residuo: " + resultado);





    }
}
