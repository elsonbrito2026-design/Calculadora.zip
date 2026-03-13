# MAPA VISUAL — Calculadora Windows PRO
# Referência rápida de toda a arquitetura do projeto

## DIAGRAMA DE CAMADAS

```
┌─────────────────────────────────────────────────────────────────────┐
│                         VIEW (Java Swing)                           │
│                                                                     │
│  CalculadoraView.java  ←→  NavLateral.java (☰ hambúrguer)          │
│         │                        │                                  │
│         ├─── PainelPadrao        ├─── EstiloTema (6 temas)         │
│         ├─── PainelCientifico    └─── PainelHistMem                │
│         ├─── PainelProgramador                                      │
│         ├─── PainelGrafico       Components:                        │
│         ├─── PainelData          BotaoCalc | DisplayPanel          │
│         └─── PainelConversor                                        │
└────────────────────────────┬────────────────────────────────────────┘
                             │ notifica eventos / recebe updates
┌────────────────────────────▼────────────────────────────────────────┐
│                         VIEWMODEL                                   │
│                                                                     │
│  CalculadoraViewModel   GraficoViewModel   ConversorViewModel       │
│  (Padrão+Científ+Prog)  (exp4j parsing)    (delega 13 conversores) │
│                          DataViewModel                              │
└────────────────────────────┬────────────────────────────────────────┘
                             │ comandos
┌────────────────────────────▼────────────────────────────────────────┐
│                     CORE (sem Swing)                                │
│                                                                     │
│  CalculadoraManager  ──→  CalcEngine  ──→  RatPack                 │
│  (histórico/memória)      (Shunting-Yard)  (BigDecimal DECIMAL128) │
│                                                                     │
│  Historico.java        EntradaHistorico.java        Memoria.java   │
└─────────────────────────────────────────────────────────────────────┘
                             │
┌────────────────────────────▼────────────────────────────────────────┐
│                       CONVERSOR                                     │
│                                                                     │
│  ConversorBase (interface)                                          │
│  ├── Moeda         ├── Volume       ├── Comprimento                 │
│  ├── PesoMassa     ├── Temperatura  ├── Energia                     │
│  ├── Area          ├── Velocidade   ├── Tempo                       │
│  ├── Potencia      ├── Dados        ├── Pressao                     │
│  └── Angulo                                                         │
└─────────────────────────────────────────────────────────────────────┘
```

## FLUXO DE UM CÁLCULO

```
[Usuário clica "7"]
  → BotaoCalc.mouseReleased()
  → CalculadoraView.notificarController("7")
  → CalculadoraViewModel.processarDigito("7")
  → CalcEngine.appendDigito("7")
  → RatPack.(nenhuma operação ainda)
  → CalcEngine.retornarEstado() → "7"
  → CalculadoraViewModel.notificarView("7", "")
  → DisplayPanel.atualizar(resultado="7", expressao="")
  → [Display mostra: 7]

[Usuário clica "+"]
  → CalculadoraViewModel.processarOperador("+")
  → CalcEngine.registrarOperando(7) + registrarOperador("+")
  → DisplayPanel.atualizar(resultado="7", expressao="7 +")

[Usuário clica "3" "=" ]
  → CalcEngine.appendDigito("3")
  → CalcEngine.calcular()  →  RatPack.soma(7, 3)  →  10
  → Historico.adicionar("7 + 3 =", "10")
  → DisplayPanel.atualizar(resultado="10", expressao="7 + 3 =")
```

## FLUXO DE TROCA DE TEMA

```
[Usuário clica "🔵 Azul" na NavLateral]
  → NavLateral.onTemaSelecionado(EstiloTema.AZUL)
  → CalculadoraView.temaAtual = EstiloTema.AZUL
  → EstiloTema.AZUL.aplicarTema(frame)  ← recursivo
      para cada componente filho:
        se JPanel  → setBackground(corFundo)
        se BotaoCalc → setBackground(corBotao), setForeground(corTexto)
        se JLabel  → setForeground(corTexto)
        se JTextField → setBackground(corFundo), setForeground(corTexto)
  → SwingUtilities.updateComponentTreeUI(frame)
  → frame.repaint()
  → [Toda a UI muda instantaneamente]
```

## MODO PROGRAMADOR — FLUXO DE BITS

```
[Valor: 31 decimal]
  → CalcEngine armazena como long = 31L
  → PainelProgramador.atualizarDisplays(31L)
      → lblHex.setText("1F")
      → lblDec.setText("31")
      → lblOct.setText("37")
      → lblBin.setText("00011111")
  → atualizarBarraBits(31L)
      → para bit i de 0 a 63:
          bit_i = (31L >> i) & 1L
          labels[i].setBackground(bit_i==1 ? corAtiva : corInativa)

[Usuário clica bit 5]
  → valor ^= (1L << 5)   →  31 ^ 32 = 63
  → PainelProgramador.atualizarDisplays(63L)
      → HEX: "3F", DEC: "63", OCT: "77", BIN: "00111111"
```

## CONVERSOR — FLUXO

```
[Usuário seleciona "Comprimento" na NavLateral]
  → CalculadoraView.trocarModo(COMPRIMENTO)
  → PainelConversor.configurar(ConversorViewModel.getConversor(COMPRIMENTO))
  → PainelConversor mostra unidades do ConversorComprimento

[Usuário digita 1, seleciona metro → centímetro]
  → DocumentListener.changedUpdate()
  → ConversorViewModel.converter("1", "metro", "centímetro")
  → ConversorComprimento.converter(BigDecimal("1"), "metro", "centímetro")
      fator_metro = 1.0 (unidade base)
      fator_cm = 0.01
      resultado = 1 * 1.0 / 0.01 = 100
  → PainelConversor.setResultado("100,00")
  → PainelConversor.atualizarTabela(...)  ← mostra todas as equivalências
```
