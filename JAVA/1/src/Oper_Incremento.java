public class Oper_Incremento {
    public static void main(String[] args) {
        int valor1 = 5;
        System.out.println("Valor original: " + valor1);

        //incrementando valor1 postfijo
        valor1++;
        System.out.println("valor incrementado: " + valor1);

        //incrementando valor1 prefijo
        ++valor1;
        System.out.println("valor incrementado: " + valor1);

        valor1+=10;
        System.out.println("valor incrementado en 2: " + valor1);

        //decremento postfijo
        int valor2 = 10;
        System.out.println("valor original: " + valor2);

        valor2--;
        System.out.println("valor decremento: " + valor2);

        int valor3 = 20;
        System.out.println("valor original: " + valor3);

        //operador incremento fijo (multiplicado)
        valor3*=2;
        System.out.println("Valor incrementado: " + valor3);

        //operador incremento fijo (division)
        valor3/=2;
        System.out.println("Valor incrementado: " + valor3);


    }
}
