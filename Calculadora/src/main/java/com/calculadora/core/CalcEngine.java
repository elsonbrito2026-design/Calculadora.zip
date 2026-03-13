package com.calculadora.core;

import java.math.BigDecimal;
import java.math.BigInteger;


/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : CalcEngine.java
 * Camada    : Core
 * Descrição : Interpretador de comandos, gerenciador de precedência e suporte a modo Programador.
 *
 * @author   Antigravity
 * @version  2.5
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class CalcEngine {
    
    private BigDecimal valorAcumulado = BigDecimal.ZERO;
    private StringBuilder bufferEntrada = new StringBuilder("0");
    private String operadorPendente = "";
    private String expressaoCompleta = "";
    private boolean aguardandoNovoNumero = true;
    private boolean erro = false;
    private int radix = 10;

    public void processarDigito(String digito) {
        if (erro) limparTudo();
        
        if (aguardandoNovoNumero) {
            bufferEntrada.setLength(0);
            aguardandoNovoNumero = false;
        }
        
        if (digito.equals(".") || digito.equals(",")) {
            // Ponto decimal não é permitido em bases não-decimais no modo programador puro
            if (radix != 10) return; 

            if (bufferEntrada.indexOf(".") == -1) {
                if (bufferEntrada.length() == 0) bufferEntrada.append("0");
                bufferEntrada.append(".");
            }
        } else {
            // Em bases não-decimais, apenas dígitos válidos para a base são permitidos
            try {
                Integer.parseInt(digito, radix);
            } catch (NumberFormatException e) {
                return; // Ignora dígitos inválidos para a base atual
            }

            if (bufferEntrada.toString().equals("0")) {
                bufferEntrada.setLength(0);
            }
            bufferEntrada.append(digito);
        }
    }

    public void processarOperador(String operador) {
        if (erro) return;

        if (isConstante(operador)) {
            aplicarConstante(operador);
            return;
        }

        if (isUnario(operador)) {
            aplicarUnario(operador);
            return;
        }

        // Operadores binários
        if (!operadorPendente.isEmpty()) {
            executarOperacaoPendente();
        } else {
            valorAcumulado = getValorNoBuffer();
        }

        operadorPendente = operador;
        expressaoCompleta = formatarParaExpressao(valorAcumulado) + " " + operador;
        aguardandoNovoNumero = true;
    }

    private void executarOperacaoPendente() {
        try {
            BigDecimal valorSeguinte = getValorNoBuffer();
            valorAcumulado = switch (operadorPendente) {
                case "+" -> RatPack.soma(valorAcumulado, valorSeguinte);
                case "-" -> RatPack.subtrai(valorAcumulado, valorSeguinte);
                case "*" -> RatPack.multiplica(valorAcumulado, valorSeguinte);
                case "/" -> RatPack.divide(valorAcumulado, valorSeguinte);
                case "mod" -> RatPack.modulo(valorAcumulado, valorSeguinte);
                case "x^y" -> new BigDecimal(Math.pow(valorAcumulado.doubleValue(), valorSeguinte.doubleValue()), RatPack.MC);
                
                // Bitwise
                case "And" -> new BigDecimal(valorAcumulado.toBigInteger().and(valorSeguinte.toBigInteger()));
                case "Or" -> new BigDecimal(valorAcumulado.toBigInteger().or(valorSeguinte.toBigInteger()));
                case "Xor" -> new BigDecimal(valorAcumulado.toBigInteger().xor(valorSeguinte.toBigInteger()));
                case "Lsh" -> new BigDecimal(valorAcumulado.toBigInteger().shiftLeft(valorSeguinte.intValue()));
                case "Rsh" -> new BigDecimal(valorAcumulado.toBigInteger().shiftRight(valorSeguinte.intValue()));
                
                default -> valorSeguinte;
            };
            atualizarBufferComResultado(valorAcumulado);
        } catch (Exception e) {
            ativarErro();
        }
    }

    public void calcularIgual() {
        if (erro || operadorPendente.isEmpty()) return;
        executarOperacaoPendente();
        operadorPendente = "";
        expressaoCompleta = "";
        aguardandoNovoNumero = true;
    }

    private void aplicarUnario(String op) {
        try {
            BigDecimal n = getValorNoBuffer();
            BigDecimal res = switch (op) {
                case "x²" -> RatPack.potencia(n, 2);
                case "√x" -> RatPack.raizQuadrada(n);
                case "1/x" -> RatPack.inverso(n);
                case "+/-" -> n.negate();
                case "%" -> RatPack.percentual(n, valorAcumulado.equals(BigDecimal.ZERO) ? BigDecimal.ONE : valorAcumulado);
                case "n!" -> RatPack.fatorial(n.intValue());
                case "log" -> RatPack.logaritmo(n);
                case "ln" -> RatPack.logNatural(n);
                case "sin" -> RatPack.seno(n);
                case "cos" -> RatPack.cosseno(n);
                case "tan" -> RatPack.tangente(n);
                case "abs", "|x|" -> n.abs();
                case "exp" -> new BigDecimal(Math.exp(n.doubleValue()), RatPack.MC);
                case "10^x" -> new BigDecimal(Math.pow(10, n.doubleValue()), RatPack.MC);
                
                // Bitwise Unário
                case "Not" -> new BigDecimal(n.toBigInteger().not());
                
                default -> n;
            };
            atualizarBufferComResultado(res);
            // Unários não alteram o valor acumulado nem o operador pendente de uma operação binária em curso
            // Eles apenas transformam o valor atual da entrada
            aguardandoNovoNumero = false; 
        } catch (Exception e) {
            ativarErro();
        }
    }

    private void aplicarConstante(String op) {
        BigDecimal val = op.equals("π") ? new BigDecimal(Math.PI) : new BigDecimal(Math.E);
        atualizarBufferComResultado(val);
        aguardandoNovoNumero = false;
    }

    private void atualizarBufferComResultado(BigDecimal res) {
        bufferEntrada.setLength(0);
        if (radix == 10) {
            bufferEntrada.append(res.round(RatPack.MC).stripTrailingZeros().toPlainString());
        } else {
            // Em bases não-decimais, mostramos apenas a parte inteira
            bufferEntrada.append(res.toBigInteger().toString(radix).toUpperCase());
        }
    }

    private BigDecimal getValorNoBuffer() {
        try {
            String s = bufferEntrada.toString();
            if (s.isEmpty() || s.equals("-") || s.equals("0")) return BigDecimal.ZERO;
            if (radix == 10) {
                return new BigDecimal(s);
            } else {
                return new BigDecimal(new BigInteger(s, radix));
            }
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    public void setRadix(int radix) {
        // Quando muda a base, o valor atual deve ser convertido
        BigDecimal atual = getValorNoBuffer();
        this.radix = radix;
        atualizarBufferComResultado(atual);
    }

    public int getRadix() {
        return radix;
    }

    private boolean isConstante(String op) {
        return op.equals("π") || op.equals("e");
    }

    private boolean isUnario(String op) {
        return switch (op) {
            case "x²", "√x", "1/x", "+/-", "%", "n!", "log", "ln", "sin", "cos", "tan", "abs", "exp", "|x|", "10^x", "Not" -> true;
            default -> false;
        };
    }

    private void ativarErro() {
        bufferEntrada.setLength(0);
        bufferEntrada.append("Erro");
        erro = true;
        aguardandoNovoNumero = true;
    }

    public void limparTudo() {
        valorAcumulado = BigDecimal.ZERO;
        bufferEntrada.setLength(0);
        bufferEntrada.append("0");
        operadorPendente = "";
        expressaoCompleta = "";
        aguardandoNovoNumero = true;
        erro = false;
    }

    public void limparEntrada() {
        bufferEntrada.setLength(0);
        bufferEntrada.append("0");
        aguardandoNovoNumero = true;
    }

    public void apagarUltimo() {
        if (erro || aguardandoNovoNumero) return;
        if (bufferEntrada.length() > 0) {
            bufferEntrada.setLength(bufferEntrada.length() - 1);
            if (bufferEntrada.length() == 0 || bufferEntrada.toString().equals("-")) {
                bufferEntrada.setLength(0);
                bufferEntrada.append("0");
            }
        }
    }

    public String getDisplayEntrada() {
        String s = bufferEntrada.toString();
        if (s.isEmpty()) return "0";
        if (s.equals("Erro")) return "Erro";
        return s.replace(".", ",");
    }

    public String getExpressaoCompleta() {
        return expressaoCompleta;
    }

    private String formatarParaExpressao(BigDecimal n) {
        if (radix == 10) return n.stripTrailingZeros().toPlainString();
        return n.toBigInteger().toString(radix).toUpperCase();
    }

    public String getValorFormatado(int base) {
        try {
            return getValorNoBuffer().toBigInteger().toString(base).toUpperCase();
        } catch (Exception e) {
            return "0";
        }
    }
}
