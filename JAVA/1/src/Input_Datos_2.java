import javax.swing.*;

public class Input_Datos_2 {
    public static void main(String[] args) {
        String nombre;
        String edad;


        //ingreso de datos
        nombre = JOptionPane.showInputDialog(null, "Ingrese su nombre...");
        String edad2 = JOptionPane.showInputDialog(null, "Ingrese su edad... ");
        edad = String.valueOf(Integer.parseInt(edad2));

        //mostrar datos
        JOptionPane.showMessageDialog(null,"Nombre: "+ nombre+"\n"+
                "edad: "+edad);
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();


    }
}
