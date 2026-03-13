package com.calculadora.view.components;

import com.calculadora.view.theme.EstiloTema;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : BotaoCalc.java
 * Camada    : View/Components
 * Descrição : JButton customizado arredondado com suporte a temas.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class BotaoCalc extends JButton {
    
    private EstiloTema temaAtivo;
    private boolean isHovered = false;
    private boolean isPressed = false;
    private boolean isIgual = false;

    public BotaoCalc(String texto, EstiloTema tema) {
        super(texto);
        this.temaAtivo = tema;
        this.isIgual = texto.equals("=");
        
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFont(new Font("Segoe UI", Font.PLAIN, 16));
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
            @Override
            public void mousePressed(MouseEvent e) {
                isPressed = true;
                repaint();
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
                repaint();
            }
        });
    }

    public void setTema(EstiloTema novoTema) {
        this.temaAtivo = novoTema;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Color corFundo;
        if (isIgual) {
            corFundo = temaAtivo.getIgual();
        } else if (isPressed) {
            corFundo = temaAtivo.getPressed();
        } else if (isHovered) {
            corFundo = temaAtivo.getHover();
        } else {
            corFundo = temaAtivo.getBotao();
        }
        
        g2.setColor(corFundo);
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 8, 8));
        
        g2.setColor(temaAtivo.getTexto());
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
        g2.drawString(getText(), x, y);
        
        g2.dispose();
    }
}
