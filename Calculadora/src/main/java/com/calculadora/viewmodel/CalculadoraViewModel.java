package com.calculadora.viewmodel;

import com.calculadora.core.CalcEngine;
import com.calculadora.view.components.DisplayPanel;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : CalculadoraViewModel.java
 * Camada    : ViewModel
 * Descrição : Gerencia o estado da calculadora e comunica com a View.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class CalculadoraViewModel {
    
    private final CalcEngine engine;
    private final DisplayPanel display;

    public CalculadoraViewModel(DisplayPanel display) {
        this.engine = new CalcEngine();
        this.display = display;
    }

    public void adicionarDigito(String digito) {
        engine.processarDigito(digito);
        atualizarDisplay();
    }

    public void adicionarOperacao(String operador) {
        engine.processarOperador(operador);
        atualizarDisplay();
    }

    public void calcular() {
        engine.calcularIgual();
        atualizarDisplay();
    }

    public void limpar() {
        engine.limparTudo();
        atualizarDisplay();
    }

    public void limparEntrada() {
        engine.limparEntrada();
        atualizarDisplay();
    }

    public void apagar() {
        engine.apagarUltimo();
        atualizarDisplay();
    }

    private void atualizarDisplay() {
        display.setExpressao(engine.getExpressaoCompleta());
        display.setResultado(engine.getDisplayEntrada());
    }

    public void alternarRadix(int radix) {
        engine.setRadix(radix);
        atualizarDisplay();
    }

    public String getValorEmBase(int base) {
        return engine.getValorFormatado(base);
    }

    public int getRadixAtual() {
        return engine.getRadix();
    }
}
