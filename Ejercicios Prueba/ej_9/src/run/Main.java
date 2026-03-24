package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Dado un puntaje (0–100), clasifica: 90–100 Excelente, 70–89 Bueno, 60–69 Regular, <60 Deficiente.

        int nota;

        nota = Integer.parseInt(JOptionPane.showInputDialog("Digita tu nota: "));

        if (nota <= 100 && nota >= 90) {
            JOptionPane.showMessageDialog(null,"Tu nota es excelente!");
        }else if (nota <= 89 && nota >= 70) {
            JOptionPane.showMessageDialog(null, "Tu nota es Buena, pero podrias mejorar.");
        } else if (nota <= 69 && nota >= 60) {
            JOptionPane.showMessageDialog(null, "Tu nota es Regular.");
        } else if (nota < 60) {
            JOptionPane.showMessageDialog(null, "Tu nota es Deficiente, que decepcionante.");
        }else{
            JOptionPane.showMessageDialog(null, "Tu caracter ingresado no es valido.");
        }
    }
}
