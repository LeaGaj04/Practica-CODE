public class Condicional_If_Or {
    public static void main(String[] args) {
        boolean Domingo = false;
        boolean Vacaciones = false, Licencia = true;

        //ingresando datos
        if(Domingo ==true || Vacaciones==true || Licencia==true){
            System.out.println("Acceso denegado a la empresa");


        }else {
            System.out.println("Acceso concedido");
        }
    }
}
