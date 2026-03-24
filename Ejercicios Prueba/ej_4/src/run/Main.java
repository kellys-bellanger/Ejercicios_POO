package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
         int num1;

         num1 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa tu numero y determinare si es par o impar: "));

         if ( num1 % 2 == 0){
             JOptionPane.showMessageDialog(null, "Tu numero es par!!!.");
         }else{
             JOptionPane.showMessageDialog(null,"Tu numero es impar.");
         }
    }
}
