package com.calculadora.view.modos;

import com.calculadora.view.components.BotaoCalc;
import com.calculadora.view.theme.EstiloTema;
import com.calculadora.viewmodel.CalculadoraViewModel;
import javax.swing.*;
import java.awt.*;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : PainelCientifico.java
 * Camada    : View/Modos
 * Descrição : Interface do modo Calculadora Científica.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class PainelCientifico extends JPanel {
    
    private final CalculadoraViewModel viewModel;
    public PainelCientifico(CalculadoraViewModel viewModel, EstiloTema tema) {
        this.viewModel = viewModel;
        setOpaque(false);
        setLayout(new GridLayout(7, 5, 2, 2)); // 7 linhas, 5 colunas para extra funções
        
        String[] botoes = {
            "2nd", "π", "e", "C", "Back",
            "x²", "1/x", "|x|", "exp", "mod",
            "√x", "(", ")", "n!", "÷",
            "x^y", "7", "8", "9", "×",
            "10^x", "4", "5", "6", "-",
            "log", "1", "2", "3", "+",
            "ln", "+/-", "0", ",", "="
        };

        for (String txt : botoes) {
            BotaoCalc btn = new BotaoCalc(txt, tema);
            btn.addActionListener(e -> processarClique(txt));
            add(btn);
        }
    }

    private void processarClique(String comando) {
        if ("0123456789,".contains(comando)) {
            viewModel.adicionarDigito(comando.replace(",", "."));
        } else if ("+-×÷-".contains(comando)) {
            String op = comando.replace("×", "*").replace("÷", "/");
            viewModel.adicionarOperacao(op);
        } else if ("x² √x 1/x +/- % π e |x| exp n! log ln sin cos tan abs 10^x".contains(comando)) {
            viewModel.adicionarOperacao(comando);
        } else if (comando.equals("x^y")) {
            viewModel.adicionarOperacao("x^y");
        } else if (comando.equals("mod")) {
            viewModel.adicionarOperacao("mod");
        } else if (comando.equals("=")) {
            viewModel.calcular();
        } else if (comando.equals("C")) {
            viewModel.limpar();
        } else if (comando.equals("Back")) {
            viewModel.apagar();
        }
    }
}
