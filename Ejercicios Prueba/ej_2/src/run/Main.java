package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        double nota1;
        double nota2;
        double nota3;

        nota1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su primera nota: "));
        nota2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su segunda nota: "));
        nota3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su tercera nota: "));

        double result = (nota1+nota2+nota3)/3;
        JOptionPane.showMessageDialog(null, "Su nota final es de: "+result);
        if (result >= 70){
            JOptionPane.showMessageDialog(null, "Aprobaste!!");
        }else{
            JOptionPane.showMessageDialog(null, "Reprobaste :(");
        }


    }
}
