package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Programa que le dice a un trabajador cuando seria su salario con 500 cordobas mas.
        int total;

        total = Integer.parseInt(JOptionPane.showInputDialog("Ingresa tu el monto que ganas mensualmente: "));

        int result = total+500;

        if (total <8000){
            JOptionPane.showMessageDialog(null, "Recibes un bono de 500 cordobas. \n El total de salario es de: "+result);
        }else {
            JOptionPane.showMessageDialog(null, "No recibes ningun bono por que ganas mucho.");
        }

    }
}
