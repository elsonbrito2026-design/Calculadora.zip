package com.calculadora.view.components;

import com.calculadora.view.theme.EstiloTema;
import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : NavLateral.java
 * Camada    : View/Components
 * Descrição : Menu lateral de navegação com troca de modos e temas.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class NavLateral extends JPanel {
    
    private final Consumer<String> onModoSelected;
    private final Consumer<EstiloTema> onTemaSelected;
    private EstiloTema tema;

    public NavLateral(EstiloTema tema, Consumer<String> onModoSelected, Consumer<EstiloTema> onTemaSelected) {
        this.tema = tema;
        this.onModoSelected = onModoSelected;
        this.onTemaSelected = onTemaSelected;
        
        setPreferredSize(new Dimension(250, 0));
        setBackground(tema.getFundo());
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.GRAY));

        addSection("CALCULADORA");
        addMenuItem("Padrão", "MODO_PADRAO");
        addMenuItem("Científica", "MODO_CIENTIFICO");
        addMenuItem("Gráfica", "MODO_GRAFICO");
        addMenuItem("Programador", "MODO_PROGRAMADOR");
        
        add(Box.createVerticalStrut(20));
        addSection("TEMAS");
        for (EstiloTema t : EstiloTema.values()) {
            addTemaItem(t);
        }
    }

    private void addSection(String titulo) {
        JLabel label = new JLabel(titulo);
        label.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 12));
        label.setForeground(tema.getTextoSec());
        label.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 20));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(label);
    }

    private void addMenuItem(String label, String acao) {
        JButton btn = new JButton(label);
        btn.setMaximumSize(new Dimension(250, 40));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setForeground(tema.getTexto());
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
        btn.addActionListener(e -> onModoSelected.accept(acao));
        add(btn);
    }

    private void addTemaItem(EstiloTema t) {
        JButton btn = new JButton("⬤ " + t.getNome());
        btn.setMaximumSize(new Dimension(250, 40));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setForeground(t == tema ? t.getIgual() : tema.getTexto());
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
        btn.addActionListener(e -> onTemaSelected.accept(t));
        add(btn);
    }

    public void setTema(EstiloTema novoTema) {
        this.tema = novoTema;
        setBackground(novoTema.getFundo());
        // Aqui deveria dar refresh nos itens do menu
        repaint();
    }
}
