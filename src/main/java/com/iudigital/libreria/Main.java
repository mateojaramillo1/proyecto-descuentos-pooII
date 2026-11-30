/**
 * Main.java
 * En esta clase puse el metodo main para iniciar el programa y abrir la ventana principal.
 */
package com.iudigital.libreria;

import com.iudigital.libreria.vista.VentanaLibreria;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("No se pudo aplicar la apariencia del sistema, se usa la de Swing.");
        }
        SwingUtilities.invokeLater(() -> new VentanaLibreria().setVisible(true));
    }
}
