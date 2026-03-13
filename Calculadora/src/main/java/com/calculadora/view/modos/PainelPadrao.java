package com.calculadora.view.modos;

import com.calculadora.view.components.BotaoCalc;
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
 * Arquivo   : PainelPadrao.java
 * Camada    : View/Modos
 * Descrição : Interface do modo Calculadora Padrão.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class PainelPadrao extends JPanel {
    
    private final CalculadoraViewModel viewModel;

    public PainelPadrao(CalculadoraViewModel viewModel, EstiloTema tema) {
        this.viewModel = viewModel;
        setOpaque(false);
        setLayout(new GridLayout(6, 4, 2, 2));
        
        String[] botoes = {
            "%", "CE", "C", "Back",
            "1/x", "x²", "√x", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ",", "="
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
        } else if ("x² √x 1/x +/- %".contains(comando)) {
            viewModel.adicionarOperacao(comando);
        } else if (comando.equals("=")) {
            viewModel.calcular();
        } else if (comando.equals("C")) {
            viewModel.limpar();
        } else if (comando.equals("CE")) {
            viewModel.limparEntrada();
        } else if (comando.equals("Back")) {
            viewModel.apagar();
        }
    }
}
