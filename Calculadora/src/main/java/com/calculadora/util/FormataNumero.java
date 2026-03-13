/**
 * ============================================================
 * CALCULADORA WINDOWS - Java Swing Edition
 * ============================================================
 *
 * Arquivo    : FormataNumero.java
 * Pacote     : com.calculadora.util
 * Descrição  : Utilitário para formatação de números em BigDecimal.
 *
 * Baseado em : ProjetoCalculadora.java (versão original)
 * Referência : github.com/microsoft/calculator
 *
 * @author     Antigravity
 * @version    2.0
 * @since      2024
 * ============================================================
 */
package com.calculadora.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Utilitário para formatar números seguindo o padrão brasileiro (vírgula como decimal).
 */
public final class FormataNumero {

    private static final Locale LOCALE_BR = new Locale("pt", "BR");
    private static int casasDecimais = 2; // Padrão

    private FormataNumero() {
        // Impede instanciação
    }

    /**
     * Define o número de casas decimais para a exibição.
     * @param casas Número de casas (2, 4 ou 6)
     */
    public static void setCasasDecimais(int casas) {
        casasDecimais = casas;
    }

    /**
     * Formata um BigDecimal para exibição no display.
     * 
     * @param valor O valor BigDecimal a ser formatado.
     * @return String formatada com separadores de milhar e vírgula decimal.
     */
    public static String formatar(BigDecimal valor) {
        if (valor == null) return "0";

        DecimalFormatSymbols symbols = new DecimalFormatSymbols(LOCALE_BR);
        symbols.setDecimalSeparator(',');
        symbols.setGroupingSeparator('.');

        // Padrão que não mostra decimais se forem zero, mas respeita o limite
        String pattern = "#,##0";
        if (casasDecimais > 0) {
            pattern += "." + "#".repeat(casasDecimais);
        }

        DecimalFormat df = new DecimalFormat(pattern, symbols);
        df.setRoundingMode(RoundingMode.HALF_UP);
        
        return df.format(valor);
    }

    /**
     * Formata uma expressão para o display secundário.
     * 
     * @param valor O valor.
     * @return String limpa para expressão.
     */
    public static String formatarParaExpressao(BigDecimal valor) {
        if (valor == null) return "0";
        return valor.stripTrailingZeros().toPlainString().replace(".", ",");
    }
}
