import java.util.Scanner;

public class Clase_String {
    public static void main(String[] args) {
        String palabra1, palabra2;
        Scanner entrada = new Scanner(System.in);

        //ingreso de datos
        System.out.println("ingrese primera palabra... ");
        palabra1 = entrada.next();
        System.out.println("ingrese segunda palabra... ");
        palabra2 = entrada.next();

        //comparar textos
        if(palabra1.equals(palabra2)){
            System.out.println(palabra1 + " es igual a: " + palabra2);

        }else {
            System.out.println("No son palabras iguales");
        }

        //comparar textos sin tomar en cuenta mayusculas
        if(palabra1.equalsIgnoreCase(palabra2)){
            System.out.println(palabra1 + " es igual a " + palabra2 + "\n"
                    + " sin tomar en cuenta las mayusculas ");
        }else {
            System.out.println(palabra1 + " no es igual a " + palabra2 + "\n"
                    + "sin tomar en cuenta las mayusculas");
        }

        //comparar cantidad de caracteres
        if(palabra1.compareTo(palabra2)==0){
            System.out.println(palabra1 + " tiene las mismas letras que: " + palabra2);
        }else {
            if (palabra1.compareTo(palabra2)>0){
                System.out.println(palabra1 + " tiene mas letras que: " + palabra2);
            }else {
                System.out.println(palabra1 + " tiene menos letras que: " + palabra2);
            }
        }

        //saber posicion letra de una palabra
        char caracter = palabra1.charAt(0);
        System.out.println("primera letra de " + palabra1 + ":" + caracter);

        //el usar lee las palabras desde el 0 dando a entender que esa el la incial si mi palabra es cero la c sera el 0 y 1 la letra e y asi sucesivamente

        //saber cantidad de letras de un texto
        System.out.println("Cantidad de letras de mi palabra 1: " + palabra1.length());
        System.out.println("Cantidad de letras de mi palabra 2: " + palabra2.length());

        //identificar varios carecteres en un texto o palabra comenzando en el primer numero y osea 0 y cuantos muetra con el segundo numero osea 3
        System.out.println("caracteres desde el 0 al 3 en mi palabra 1: " + palabra1.substring(0,3));
        System.out.println("Caracteres desde el 0  al 3 en mi palabra 1: " + palabra2.substring(1,2));

        //buscar caracteres que coincidan en dos palabras
        int coincidencia = palabra1.indexOf(palabra2);
        if(coincidencia==-1){
            System.out.println(palabra1 + "no contiene ninguna coincidencia: " + palabra2);

        }else {
            System.out.println(palabra1 + " tiene coincidencia con:  " + palabra2);
        }

        //llevar a mayusculas
        System.out.println(palabra1 + " en mayusculas es: " + palabra1.toUpperCase());

        //llevar a minusculas
        System.out.println(palabra1 + " en minusculas es: " + palabra1.toLowerCase());

    }
}
