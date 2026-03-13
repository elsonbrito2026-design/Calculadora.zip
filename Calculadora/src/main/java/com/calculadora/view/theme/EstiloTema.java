package com.calculadora.view.theme;

import javax.swing.*;
import java.awt.*;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : EstiloTema.java
 * Camada    : View/Theme
 * Descrição : Enum com 6 temas visuais e lógica de aplicação.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public enum EstiloTema {
    //  nome      fundo      botao      hover      pressed    igual      texto      textoSec   textoDisplay
    ESCURO ("Escuro",  "#1F1F1F","#323232","#3D3D3D","#4A4A4A","#0078D4","#FFFFFF","#A0A0A0","#FFFFFF"),
    CLARO  ("Claro",   "#F3F3F3","#E8E8E8","#D8D8D8","#C8C8C8","#0067C0","#000000","#555555","#000000"),
    AZUL   ("Azul",    "#003366","#004C99","#005CB8","#0069D0","#00AAFF","#FFFFFF","#CCE5FF","#FFFFFF"),
    VERDE  ("Verde",   "#1A3A1A","#2D5A2D","#3A703A","#478A47","#4CAF50","#AFFFAF","#C8FFC8","#CCFFCC"),
    ROSA   ("Rosa",    "#3D1A2E","#5C2A45","#7A3A5C","#8A4A6C","#E91E8C","#FFB6C1","#FFD6E0","#FFB6C1"),
    ROXO   ("Roxo",    "#1A0D33","#2E1A52","#3D2470","#4D3080","#7C4DFF","#E0C8FF","#EDE0FF","#E0C8FF");

    private final String nome;
    private final Color fundo;
    private final Color botao;
    private final Color hover;
    private final Color pressed;
    private final Color igual;
    private final Color texto;
    private final Color textoSec;
    private final Color textoDisplay;

    EstiloTema(String nome, String fundo, String botao, String hover, String pressed, 
               String igual, String texto, String textoSec, String textoDisplay) {
        this.nome = nome;
        this.fundo = Color.decode(fundo);
        this.botao = Color.decode(botao);
        this.hover = Color.decode(hover);
        this.pressed = Color.decode(pressed);
        this.igual = Color.decode(igual);
        this.texto = Color.decode(texto);
        this.textoSec = Color.decode(textoSec);
        this.textoDisplay = Color.decode(textoDisplay);
    }

    public String getNome() { return nome; }
    public Color getFundo() { return fundo; }
    public Color getBotao() { return botao; }
    public Color getHover() { return hover; }
    public Color getPressed() { return pressed; }
    public Color getIgual() { return igual; }
    public Color getTexto() { return texto; }
    public Color getTextoSec() { return textoSec; }
    public Color getTextoDisplay() { return textoDisplay; }

    /**
     * Propaga o tema recursivamente para todos os componentes do container.
     */
    public void aplicarTema(Container raiz) {
        raiz.setBackground(fundo);
        for (Component c : raiz.getComponents()) {
            if (c instanceof JPanel) {
                aplicarTema((Container) c);
            } else if (c instanceof JLabel) {
                c.setForeground(texto);
            } else if (c instanceof JButton) {
                // Lógica de botão customizada seria aplicada aqui
                // ou no próprio componente BotaoCalc
            }
        }
    }

    public Color getCorBit(boolean ativo) {
        return ativo ? igual : botao;
    }
}
