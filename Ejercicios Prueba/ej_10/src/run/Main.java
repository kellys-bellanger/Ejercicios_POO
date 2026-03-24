package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Anio bisiesto
         int anio;

         anio = Integer.parseInt(JOptionPane.showInputDialog("Dime un año y te dire si es bisiesto o no."));

         if ((anio %4 == 0 && anio %100 !=0) || (anio %400 == 0)){
             JOptionPane.showMessageDialog(null,"Tu año es bisiesto.");
         }else{
             JOptionPane.showMessageDialog(null, "El año " + anio + " NO es bisiesto. ", "Resultado", JOptionPane.WARNING_MESSAGE);
         }
    }
}
