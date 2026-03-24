package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Programa para saber si una persona es mayor o menor de edad

        int age;

        age = Integer.parseInt(JOptionPane.showInputDialog("Ingresa tu edad: "));

        if (age >= 18){
            JOptionPane.showMessageDialog(null, "Tu edad es de:" +age+ "\n Eres mayor de edad. ");
        }else{
            JOptionPane.showMessageDialog(null, "Tu edad es de:" +age+ "\n Eres menor de edad.");
        }
    }
}
