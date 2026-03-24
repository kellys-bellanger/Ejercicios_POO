package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        double mon1;
        double mon2;

        mon1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el monto de su compra: "));

        if (mon1 > 1000) {
            mon2 = mon1 * 0.90;
            JOptionPane.showMessageDialog(null, "Aplicas al descuento!, tu nuevo monto a pagar es de: "+mon2);
        }else {
            JOptionPane.showMessageDialog(null, "No aplicas al descuento. :(");
        }
    }
}
