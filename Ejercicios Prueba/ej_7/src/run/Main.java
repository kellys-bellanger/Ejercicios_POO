package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Indicar si dos numeros son iguales o cual es mayor.

        int num1;
        int num2;

        num1 = Integer.parseInt(JOptionPane.showInputDialog("Coloca tu primer numero: "));
        num2 = Integer.parseInt(JOptionPane.showInputDialog("Coloca tu segundo numero: "));

        if (num1 > num2) {
            JOptionPane.showMessageDialog(null, "Tu numero mayor es: "+num1);
        } else if (num2 > num1) {
            JOptionPane.showMessageDialog(null, "Tu numero mayor es: "+num2);
        } else if (num1 == num2) {
            JOptionPane.showMessageDialog(null, "Tus numeros son iguales.");
        }else{
            JOptionPane.showMessageDialog(null, "Ingresa un numero valido.5");
        }
    }
}
