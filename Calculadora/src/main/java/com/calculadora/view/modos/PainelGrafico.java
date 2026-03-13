package com.calculadora.view.modos;

import com.calculadora.view.theme.EstiloTema;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import javax.swing.*;
import java.awt.*;

/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : PainelGrafico.java
 * Camada    : View/Modos
 * Descrição : Interface do modo Gráfico usando JFreeChart e exp4j.
 *
 * @author   Antigravity
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
public class PainelGrafico extends JPanel {
    
    private final XYSeriesCollection dataset;
    private final JTextField inputFuncao;
    private final ChartPanel chartPanel;
    private EstiloTema tema;

    public PainelGrafico(EstiloTema tema) {
        this.tema = tema;
        setLayout(new BorderLayout());
        setOpaque(false);

        // Painel de entrada de função
        JPanel painelEntrada = new JPanel(new BorderLayout());
        painelEntrada.setOpaque(false);
        painelEntrada.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel lblFx = new JLabel("f(x) = ");
        lblFx.setForeground(tema.getTexto());
        inputFuncao = new JTextField("sin(x)");
        inputFuncao.setBackground(tema.getBotao());
        inputFuncao.setForeground(tema.getTexto());
        inputFuncao.setCaretColor(tema.getTexto());
        inputFuncao.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JButton btnPloti = new JButton("Plotar");
        btnPloti.addActionListener(e -> plotarFuncao());
        
        painelEntrada.add(lblFx, BorderLayout.WEST);
        painelEntrada.add(inputFuncao, BorderLayout.CENTER);
        painelEntrada.add(btnPloti, BorderLayout.EAST);

        // Configuração do Gráfico
        dataset = new XYSeriesCollection();
        JFreeChart chart = ChartFactory.createXYLineChart(
            null, "x", "f(x)", dataset,
            PlotOrientation.VERTICAL, false, true, false
        );
        
        chartPanel = new ChartPanel(chart);
        chartPanel.setBackground(tema.getFundo());
        
        formatarGrafico(chart);
        
        add(painelEntrada, BorderLayout.NORTH);
        add(chartPanel, BorderLayout.CENTER);
        
        plotarFuncao(); // Plot inicial
    }

    private void formatarGrafico(JFreeChart chart) {
        chart.setBackgroundPaint(tema.getFundo());
        XYPlot plot = chart.getXYPlot();
        plot.setBackgroundPaint(tema.getFundo());
        plot.setDomainGridlinePaint(tema.getTextoSec());
        plot.setRangeGridlinePaint(tema.getTextoSec());
        
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesPaint(0, tema.getIgual());
        renderer.setSeriesShapesVisible(0, false);
        plot.setRenderer(renderer);
    }

    private void plotarFuncao() {
        dataset.removeAllSeries();
        XYSeries series = new XYSeries(inputFuncao.getText());
        
        try {
            Expression e = new ExpressionBuilder(inputFuncao.getText())
                .variable("x")
                .build();
            
            for (double x = -10; x <= 10; x += 0.1) {
                e.setVariable("x", x);
                double y = e.evaluate();
                if (!Double.isNaN(y) && !Double.isInfinite(y)) {
                    series.add(x, y);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro na função: " + ex.getMessage());
        }
        
        dataset.addSeries(series);
    }

    public void setTema(EstiloTema novoTema) {
        this.tema = novoTema;
        chartPanel.setBackground(novoTema.getFundo());
        formatarGrafico(chartPanel.getChart());
        inputFuncao.setBackground(novoTema.getBotao());
        inputFuncao.setForeground(novoTema.getTexto());
        repaint();
    }
}
