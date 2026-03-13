package com.calculadora.view.modos;

import com.calculadora.view.components.BotaoCalc;
import com.calculadora.view.theme.EstiloTema;
import com.calculadora.viewmodel.CalculadoraViewModel;
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : PainelProgramador.java
 * Camada    : View/Modos
 * Descrição : Interface do modo Calculadora Programador (HEX, DEC, OCT, BIN).
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class PainelProgramador extends JPanel {
    
    private final CalculadoraViewModel viewModel;
    private final EstiloTema tema;
    private final JLabel[] lblBases = new JLabel[4];
    private final Map<String, BotaoCalc> mapaBotoes = new HashMap<>();
    private int radixAtual = 10;

    public PainelProgramador(CalculadoraViewModel viewModel, EstiloTema tema) {
        this.viewModel = viewModel;
        this.tema = tema;
        setOpaque(false);
        setLayout(new BorderLayout());
        
        // Seletor de Base
        JPanel painelBasesWrapper = new JPanel(new GridLayout(4, 1, 5, 5));
        painelBasesWrapper.setOpaque(false);
        painelBasesWrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] baseNames = {"HEX", "DEC", "OCT", "BIN"};
        int[] radices = {16, 10, 8, 2};

        for (int i = 0; i < 4; i++) {
            final int r = radices[i];
            lblBases[i] = new JLabel(baseNames[i] + "  0");
            lblBases[i].setForeground(radices[i] == r ? tema.getIgual() : tema.getTexto());
            lblBases[i].setFont(new Font("Consolas", Font.BOLD, 14));
            lblBases[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            lblBases[i].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    selecionarBase(r);
                }
            });
            painelBasesWrapper.add(lblBases[i]);
        }

        // Teclado
        JPanel teclado = new JPanel(new GridLayout(8, 4, 3, 3));
        teclado.setOpaque(false);
        String[] botoes = {
            "Lsh", "Rsh", "Or", "Xor",
            "Not", "And", "Mod", "CE",
            "D", "E", "F", "/",
            "A", "B", "C", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "=",
            "0", "+/-", ",", "DEL"
        };

        for (String txt : botoes) {
            BotaoCalc btn = new BotaoCalc(txt, tema);
            btn.addActionListener(e -> {
                processarClique(txt);
                atualizarLabelsBases();
            });
            mapaBotoes.put(txt, btn);
            teclado.add(btn);
        }

        add(painelBasesWrapper, BorderLayout.NORTH);
        add(teclado, BorderLayout.CENTER);
        
        atualizarHabilitacaoBotoes();
    }

    private void selecionarBase(int r) {
        this.radixAtual = r;
        viewModel.alternarRadix(r);
        
        // Atualiza cores dos labels
        int[] radices = {16, 10, 8, 2};
        for (int i = 0; i < 4; i++) {
            lblBases[i].setForeground(radices[i] == r ? tema.getIgual() : tema.getTexto());
        }
        
        atualizarHabilitacaoBotoes();
    }

    private void atualizarLabelsBases() {
        int[] radices = {16, 10, 8, 2};
        String[] titles = {"HEX", "DEC", "OCT", "BIN"};
        for (int i = 0; i < 4; i++) {
            lblBases[i].setText(titles[i] + "  " + viewModel.getValorEmBase(radices[i]));
        }
    }

    private void atualizarHabilitacaoBotoes() {
        String hexDigits = "ABCDEF";
        String decDigits = "0123456789";
        
        for (String key : mapaBotoes.keySet()) {
            BotaoCalc b = mapaBotoes.get(key);
            if (key.length() == 1) {
                char c = key.charAt(0);
                if (hexDigits.indexOf(c) != -1) {
                    b.setEnabled(radixAtual == 16);
                } else if (decDigits.indexOf(c) != -1) {
                    int val = Character.getNumericValue(c);
                    b.setEnabled(val < radixAtual);
                }
            }
            // Vírgula desabilitada em programador
            if (key.equals(",")) b.setEnabled(false);
        }
    }

    private void processarClique(String comando) {
        String hex = "0123456789ABCDEF";
        if (comando.length() == 1 && hex.contains(comando)) {
            viewModel.adicionarDigito(comando);
        } else if ("+-*/".contains(comando)) {
            viewModel.adicionarOperacao(comando);
        } else if (comando.equals("=")) {
            viewModel.calcular();
        } else if (comando.equals("Mod")) {
            viewModel.adicionarOperacao("mod");
        } else if (comando.equals("And") || comando.equals("Or") || comando.equals("Xor") || comando.equals("Lsh") || comando.equals("Rsh")) {
            viewModel.adicionarOperacao(comando);
        } else if (comando.equals("Not")) {
            viewModel.adicionarOperacao("Not");
        } else if (comando.equals("CE")) {
            viewModel.limparEntrada();
        } else if (comando.equals("DEL")) {
            viewModel.apagar();
        } else if (comando.equals("+/-")) {
            viewModel.adicionarOperacao("+/-");
        }
    }
}
