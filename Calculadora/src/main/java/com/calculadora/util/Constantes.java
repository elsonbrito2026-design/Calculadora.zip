/**
 * ============================================================
 * CALCULADORA WINDOWS - Java Swing Edition
 * ============================================================
 *
 * Arquivo    : Constantes.java
 * Pacote     : com.calculadora.util
 * Descrição  : Centraliza todos os símbolos, operadores e 
 *              configurações globais da aplicação.
 *
 * Baseado em : AGENTE_ANTIGRAVITY.md
 * Referência : github.com/microsoft/calculator
 *
 * @author     Antigravity
 * @version    2.0
 * @since      2024
 * ============================================================
 */
package com.calculadora.util;

/**
 * Interface de constantes para evitar hardcoding em múltiplos lugares.
 */
public final class Constantes {

    private Constantes() {
        // Impede instanciação
    }

    // Informações da App
    public static final String NOME_APP = "Calculadora Windows";
    public static final int LARGURA_JANELA = 350;
    public static final int ALTURA_JANELA = 500;
    public static final int MAX_DIGITOS = 16;

    // Dígitos
    public static final String BTN_0 = "0";
    public static final String BTN_1 = "1";
    public static final String BTN_2 = "2";
    public static final String BTN_3 = "3";
    public static final String BTN_4 = "4";
    public static final String BTN_5 = "5";
    public static final String BTN_6 = "6";
    public static final String BTN_7 = "7";
    public static final String BTN_8 = "8";
    public static final String BTN_9 = "9";
    public static final String VIRGULA = ",";

    // Operadores Básicos
    public static final String OP_SOMA = "+";
    public static final String OP_SUB  = "−"; // Usando o caractere de subtração correto
    public static final String OP_MULT = "×";
    public static final String OP_DIV  = "÷";
    public static final String IGUAL   = "=";

    // Funções Científicas/Controle
    public static final String PERCENT  = "%";
    public static final String LIMPAR_ERRO = "CE";
    public static final String LIMPAR   = "C";
    public static final String BACKSPACE = "⌫";
    public static final String INVERSO  = "1/x";
    public static final String QUADRADO = "x²";
    public static final String RAIZ     = "√x";
    public static final String SINAL    = "+/−";

    // Memória
    public static final String MEM_CLEAR  = "MC";
    public static final String MEM_RECALL = "MR";
    public static final String MEM_ADD    = "M+";
    public static final String MEM_SUB    = "M-";
    public static final String MEM_STORE  = "MS";
}
