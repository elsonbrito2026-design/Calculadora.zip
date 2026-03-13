package com.calculadora.view.components;

import com.calculadora.view.theme.EstiloTema;
import javax.swing.*;
import java.awt.*;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : DisplayPanel.java
 * Camada    : View/Components
 * Descrição : Painel de display para resultado e expressão atual.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class DisplayPanel extends JPanel {
    
    private JLabel labelExpressao;
    private JLabel labelResultado;

    public DisplayPanel(EstiloTema tema) {
        setLayout(new BorderLayout());
        setOpaque(false);
        
        labelExpressao = new JLabel("", SwingConstants.RIGHT);
        labelExpressao.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        labelExpressao.setForeground(tema.getTextoSec());
        labelExpressao.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        
        labelResultado = new JLabel("0", SwingConstants.RIGHT);
        labelResultado.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 48));
        labelResultado.setForeground(tema.getTextoDisplay());
        labelResultado.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        add(labelExpressao, BorderLayout.NORTH);
        add(labelResultado, BorderLayout.CENTER);
    }

    public void setExpressao(String expressao) {
        labelExpressao.setText(expressao);
    }

    public void setResultado(String resultado) {
        labelResultado.setText(resultado);
    }

    public void setTema(EstiloTema novoTema) {
        labelExpressao.setForeground(novoTema.getTextoSec());
        labelResultado.setForeground(novoTema.getTextoDisplay());
        repaint();
    }
}
