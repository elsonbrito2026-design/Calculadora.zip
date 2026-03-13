package com.calculadora.core;

import java.math.BigDecimal;
import java.math.MathContext;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : RatPack.java
 * Camada    : Core
 * Descrição : BigDecimal math engine para precisão arbitrária.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class RatPack {
    
    // MathContext.DECIMAL128 para precisão equivalente à calculadora Windows
    public static final MathContext MC = MathContext.DECIMAL128;

    public static BigDecimal soma(BigDecimal a, BigDecimal b) {
        return a.add(b, MC);
    }

    public static BigDecimal subtrai(BigDecimal a, BigDecimal b) {
        return a.subtract(b, MC);
    }

    public static BigDecimal multiplica(BigDecimal a, BigDecimal b) {
        return a.multiply(b, MC);
    }

    public static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return a.divide(b, MC);
    }

    public static BigDecimal potencia(BigDecimal base, int exp) {
        return base.pow(exp, MC);
    }

    public static BigDecimal raizQuadrada(BigDecimal n) {
        if (n.compareTo(BigDecimal.ZERO) < 0) {
            throw new ArithmeticException("Raiz de número negativo");
        }
        return n.sqrt(MC);
    }

    public static BigDecimal inverso(BigDecimal n) {
        if (n.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return BigDecimal.ONE.divide(n, MC);
    }

    public static BigDecimal percentual(BigDecimal n, BigDecimal base) {
        // n% de base = (base * n) / 100
        return base.multiply(n, MC).divide(new BigDecimal("100"), MC);
    }

    public static BigDecimal modulo(BigDecimal a, BigDecimal b) {
        return a.remainder(b, MC);
    }

    public static BigDecimal seno(BigDecimal rad) {
        return new BigDecimal(Math.sin(rad.doubleValue()), MC);
    }

    public static BigDecimal cosseno(BigDecimal rad) {
        return new BigDecimal(Math.cos(rad.doubleValue()), MC);
    }

    public static BigDecimal tangente(BigDecimal rad) {
        return new BigDecimal(Math.tan(rad.doubleValue()), MC);
    }

    public static BigDecimal logaritmo(BigDecimal n) {
        return new BigDecimal(Math.log10(n.doubleValue()), MC);
    }

    public static BigDecimal logNatural(BigDecimal n) {
        return new BigDecimal(Math.log(n.doubleValue()), MC);
    }

    public static BigDecimal fatorial(int n) {
        if (n < 0 || n > 20) {
            throw new ArithmeticException("Fatorial inválido");
        }
        BigDecimal res = BigDecimal.ONE;
        for (int i = 2; i <= n; i++) {
            res = res.multiply(new BigDecimal(i), MC);
        }
        return res;
    }
}
