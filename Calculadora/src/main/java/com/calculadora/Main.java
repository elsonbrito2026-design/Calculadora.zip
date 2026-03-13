package com.calculadora;

import com.calculadora.view.CalculadoraView;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : Main.java
 * Descrição : Ponto de entrada da aplicação PRO.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class Main {
    public static void main(String[] args) {
        // Tenta usar o LookAndFeel do sistema para melhor integração (Windows 10/11)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback para cross-platform
        }

        SwingUtilities.invokeLater(() -> {
            CalculadoraView calc = new CalculadoraView();
            calc.setVisible(true);
        });
    }
}
