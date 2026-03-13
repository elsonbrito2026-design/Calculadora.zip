package com.calculadora.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalcEngineTest {

    @Test
    public void testSomaBasica() {
        CalcEngine engine = new CalcEngine();
        engine.processarDigito("5");
        engine.processarOperador("+");
        engine.processarDigito("3");
        engine.calcularIgual();
        assertEquals("8", engine.getDisplayEntrada());
    }

    @Test
    public void testSubtracao() {
        CalcEngine engine = new CalcEngine();
        engine.processarDigito("1");
        engine.processarDigito("0");
        engine.processarOperador("-");
        engine.processarDigito("4");
        engine.calcularIgual();
        assertEquals("6", engine.getDisplayEntrada());
    }

    @Test
    public void testRaizQuadrada() {
        CalcEngine engine = new CalcEngine();
        engine.processarDigito("2");
        engine.processarDigito("5");
        engine.processarOperador("√x");
        assertEquals("5", engine.getDisplayEntrada());
    }

    @Test
    public void testFatorial() {
        CalcEngine engine = new CalcEngine();
        engine.processarDigito("5");
        engine.processarOperador("n!");
        assertEquals("120", engine.getDisplayEntrada());
    }
}
