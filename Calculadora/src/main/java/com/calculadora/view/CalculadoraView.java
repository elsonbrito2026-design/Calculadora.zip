package com.calculadora.view;

import com.calculadora.view.components.*;
import com.calculadora.view.modos.*;
import com.calculadora.view.theme.EstiloTema;
import com.calculadora.viewmodel.CalculadoraViewModel;

import javax.swing.*;
import java.awt.*;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : CalculadoraView.java
 * Camada    : View
 * Descrição : Janela principal que orquestra modos e componentes.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class CalculadoraView extends JFrame {
    
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel painelModos = new JPanel(cardLayout);
    private final DisplayPanel display;
    private final NavLateral nav;
    private final CalculadoraViewModel viewModel;
    private EstiloTema temaAtual = EstiloTema.ESCURO;

    public CalculadoraView() {
        setTitle("Calculadora Projeto SENAI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(380, 600)); // Um pouco mais largo para modos científicos
        
        display = new DisplayPanel(temaAtual);
        viewModel = new CalculadoraViewModel(display);
        
        nav = new NavLateral(temaAtual, this::trocarModo, this::aplicarTema);
        nav.setVisible(false);

        // Botão de Menu (Hambúrguer)
        JButton btnMenu = new JButton("☰");
        btnMenu.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
        btnMenu.setContentAreaFilled(false);
        btnMenu.setBorderPainted(false);
        btnMenu.setFocusPainted(false);
        btnMenu.setForeground(temaAtual.getTexto());
        btnMenu.addActionListener(e -> nav.setVisible(!nav.isVisible()));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);
        topo.add(btnMenu, BorderLayout.WEST);
        topo.add(display, BorderLayout.CENTER);

        // Registro de Modos
        painelModos.setOpaque(false);
        painelModos.add(new PainelPadrao(viewModel, temaAtual), "MODO_PADRAO");
        painelModos.add(new PainelCientifico(viewModel, temaAtual), "MODO_CIENTIFICO");
        painelModos.add(new PainelGrafico(temaAtual), "MODO_GRAFICO");
        painelModos.add(new PainelProgramador(viewModel, temaAtual), "MODO_PROGRAMADOR");

        setLayout(new BorderLayout());
        add(nav, BorderLayout.WEST);
        add(topo, BorderLayout.NORTH);
        add(painelModos, BorderLayout.CENTER);

        getContentPane().setBackground(temaAtual.getFundo());
        setLocationRelativeTo(null);
    }

    private void trocarModo(String modo) {
        cardLayout.show(painelModos, modo);
        display.setVisible(!modo.equals("MODO_GRAFICO"));
        revalidate();
    }

    private void aplicarTema(EstiloTema novoTema) {
        this.temaAtual = novoTema;
        getContentPane().setBackground(novoTema.getFundo());
        display.setTema(novoTema);
        nav.setTema(novoTema);
        
        // Atualiza recursivamente todos os componentes que suportam temas
        atualizarComponentesRec(this, novoTema);
        
        SwingUtilities.updateComponentTreeUI(this);
    }

    private void atualizarComponentesRec(Container container, EstiloTema tema) {
        for (Component c : container.getComponents()) {
            if (c instanceof BotaoCalc) {
                ((BotaoCalc) c).setTema(tema);
            } else if (c instanceof PainelGrafico) {
                ((PainelGrafico) c).setTema(tema);
            } else if (c instanceof PainelCientifico || c instanceof PainelProgramador || c instanceof PainelPadrao) {
                // Esses painéis são apenas containers de botões, os botões serão pegos na recursão
                atualizarComponentesRec((Container) c, tema);
            } else if (c instanceof Container) {
                atualizarComponentesRec((Container) c, tema);
            }
        }
    }
}
