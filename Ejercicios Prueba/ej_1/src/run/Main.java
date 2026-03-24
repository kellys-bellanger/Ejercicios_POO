package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        int num;

        num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero (positivo, negativo o 0): "));

        if (num >= 1) {
            JOptionPane.showMessageDialog(null, "Su numero es positivo.");
        } else if (num < -1) {
            JOptionPane.showMessageDialog(null, "Su numero es negativo. ");

        } else if (num == 0) {
            JOptionPane.showMessageDialog(null, "Su numero es 0.");
        }else{
            JOptionPane.showMessageDialog(null, "Su numero o caracter no es valido.");
        }


    }
}
