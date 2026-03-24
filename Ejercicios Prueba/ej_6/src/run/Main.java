package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        //Programa que pide contrasenia y usuario al admin.
        String correct1 = "Kellys";
        String correct2 = "1234";

        String user = JOptionPane.showInputDialog(null, "Ingresa tu usuario: ");
        String password = JOptionPane.showInputDialog(null, "Ingresa tu contrasenia: ");

        if (user.equals(correct1) && password.equals(correct2)) {
            JOptionPane.showMessageDialog(null, "¡Acceso permitido!\nBienvenida al sistema.");
        } else {
            JOptionPane.showMessageDialog(null, "Acceso denegado.\nUsuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
