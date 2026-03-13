# 🤖 AGENTE ANTIGRAVITY — Calculadora Windows PRO
# Execução autônoma em fases com validação em cada etapa
# ══════════════════════════════════════════════════════

## MISSÃO

Construir autonomamente o projeto Maven `calculadora-windows` v2.0,
um clone completo da Calculadora do Windows 11 em Java Swing.

Executar as fases em ordem. Validar compilação após cada fase.
Se compilação falhar: corrigir antes de avançar.

---

## FASE 0 — VERIFICAÇÃO DO AMBIENTE

```bash
java -version     # Requer 17+
mvn -version      # Requer 3.8+
```

Se Java < 17: instalar OpenJDK 17 antes de continuar.

```bash
mvn archetype:generate \
  -DgroupId=com.calculadora \
  -DartifactId=calculadora-windows \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DarchetypeVersion=1.4 \
  -DinteractiveMode=false

cd calculadora-windows
mkdir -p src/main/java/com/calculadora/{core,converter,viewmodel,view/{theme,components,modos,conversores},util}
```

---

## FASE 1 — BASE (sem dependências)

Criar nesta ordem:
1. `pom.xml` (com jfreechart 1.5.4 + exp4j 0.4.8)
2. `util/Constantes.java`
3. `util/FormataNumero.java`
4. `view/theme/EstiloTema.java`

```bash
mvn compile   # Deve passar com 0 erros
```

---

## FASE 2 — CORE ENGINE

Criar nesta ordem:
5. `core/EntradaHistorico.java`  (record simples)
6. `core/Historico.java`         (ArrayList<EntradaHistorico>, máx 200)
7. `core/Memoria.java`           (Map de 5 slots BigDecimal)
8. `core/RatPack.java`           (BigDecimal + MathContext.DECIMAL128)
9. `core/CalcEngine.java`        (Shunting-Yard + avaliação)
10. `core/CalculadoraManager.java`

```bash
mvn compile   # Deve passar com 0 erros
```

**Validar RatPack:**
```java
// No main temporário, testar:
assert RatPack.multiplica(RatPack.divide(BigDecimal.ONE, new BigDecimal(3)), new BigDecimal(3))
    .compareTo(BigDecimal.ONE) == 0 : "1/3 * 3 deve ser 1";
```

---

## FASE 3 — CONVERSORES (13 no total)

Criar nesta ordem:
11. `converter/ConversorBase.java`       (interface)
12. `converter/ConversorTemperatura.java` (fórmulas diretas, mais simples)
13. `converter/ConversorAngulo.java`
14. `converter/ConversorComprimento.java`
15. `converter/ConversorArea.java`
16. `converter/ConversorVolume.java`
17. `converter/ConversorPesoMassa.java`
18. `converter/ConversorVelocidade.java`
19. `converter/ConversorTempo.java`
20. `converter/ConversorEnergia.java`
21. `converter/ConversorPotencia.java`
22. `converter/ConversorPressao.java`
23. `converter/ConversorDados.java`
24. `converter/ConversorMoeda.java`      (taxas fixas, sem API externa)

```bash
mvn compile   # Deve passar
```

**Padrão de conversor (exceto Temperatura):**
```java
// Cada conversor usa um Map<String, BigDecimal> de fatores para unidade-base
// converter(valor, de, para) = valor * fatores.get(de) / fatores.get(para)
// Temperatura usa fórmulas: não multiplicar fatores
```

**Unidades obrigatórias por conversor:**
- Comprimento: mm, cm, m, km, pol, pé, jarda, milha, milha-náutica, ano-luz (10)
- Peso: µg, mg, g, kg, t-métrica, lb, oz, pedra, t-curta, t-longa (10)
- Volume: ml, cl, dl, L, m³, galão-US, galão-UK, pinta, xícara, fl-oz, barril (11)
- Temperatura: Celsius, Fahrenheit, Kelvin, Rankine, Réaumur (5)
- Velocidade: m/s, km/h, mph, nó, Mach, pé/s, velocidade-da-luz (7)
- Tempo: ns, µs, ms, s, min, h, dia, semana, mês, ano, década, século (12)
- Energia: J, kJ, cal, kcal, Wh, kWh, eV, BTU, Therm (9)
- Área: mm², cm², m², km², ha, pol², pé², jarda², milha², acre (10)
- Potência: W, kW, MW, GW, CV, HP, BTU/h, cal/s (8)
- Dados: bit, B, KB, MB, GB, TB, PB, KiB, MiB, GiB, TiB (11)
- Pressão: Pa, kPa, MPa, bar, mbar, atm, mmHg, psi, kgf/cm² (9)
- Ângulo: grau, rad, grad, min-arco, seg-arco, volta (6)
- Moeda: USD, BRL, EUR, GBP, JPY, CNY, CAD, AUD, CHF, MXN, ARS, CLP, COP, PEN (14)

---

## FASE 4 — VIEWMODELS

25. `viewmodel/CalculadoraViewModel.java`
26. `viewmodel/GraficoViewModel.java`    (usa exp4j Expression)
27. `viewmodel/ConversorViewModel.java`  (factory para os 13 conversores)
28. `viewmodel/DataViewModel.java`       (LocalDate + Period)

```bash
mvn compile
```

---

## FASE 5 — COMPONENTES VIEW BASE

29. `view/components/BotaoCalc.java`    (paintComponent RoundRectangle2D raio=4)
30. `view/components/DisplayPanel.java` (expressão 18px acima, resultado 48px bold)
31. `view/components/NavLateral.java`   (slide Timer 300ms, 280px largura)
32. `view/components/PainelHistMem.java` (JTabbedPane: Histórico | Memória)

```bash
mvn compile
```

**BotaoCalc obrigatório:**
```java
@Override
protected void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    g2.setColor(getBackground());
    g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 4, 4));
    g2.dispose();
    super.paintComponent(g);
}
// setOpaque(false), setContentAreaFilled(false), setBorderPainted(false), setFocusPainted(false)
// MouseAdapter para hover/pressed usando cores do tema ativo
```

---

## FASE 6 — PAINÉIS DE MODOS

33. `view/modos/PainelPadrao.java`
34. `view/modos/PainelCientifico.java`
35. `view/modos/PainelProgramador.java`
36. `view/modos/PainelGrafico.java`
37. `view/modos/PainelData.java`
38. `view/conversores/PainelConversor.java`

```bash
mvn compile
```

**PainelProgramador — bits clicáveis:**
```java
// Criar JPanel de 64 labels clicáveis para os bits
// Organizar em 4 grupos de 16: [63-48][47-32][31-16][15-0]
// Click no bit i: valor ^= (1L << i); atualizar display
// Cor do bit ativo: tema.getCorIgual()
// Cor do bit inativo: tema.getCorBotao()
```

**PainelGrafico — JFreeChart:**
```java
XYSeriesCollection dataset = new XYSeriesCollection();
JFreeChart chart = ChartFactory.createXYLineChart(null, "x", "y", dataset,
    PlotOrientation.VERTICAL, true, false, false);
XYPlot plot = chart.getXYPlot();
// Configurar: cores do tema ativo, grid, antialiasing
// Avaliar f(x) em 500 pontos no intervalo [-10, 10]
// Cada função tem cor diferente (usar cores do tema)
ChartPanel chartPanel = new ChartPanel(chart);
// chartPanel.setMouseWheelEnabled(true) para zoom
```

---

## FASE 7 — INTEGRAÇÃO FINAL

39. `view/CalculadoraView.java`
40. `Main.java`

```bash
mvn compile   # Deve passar 100%
mvn package   # Gera JAR executável
java -jar target/calculadora-windows-2.0-jar-with-dependencies.jar
```

---

## FASE 8 — VALIDAÇÃO COMPLETA

Testar cada item e registrar resultado:

```
MODO PADRÃO:
[ ] 3 + 12 = → 15,00
[ ] 1 ÷ 3 = → 0,333333... (BigDecimal, sem 0.33333334)
[ ] 1 ÷ 0 → "Não é possível dividir por zero"
[ ] 100 + 20% = → 120,00
[ ] √9 = → 3,00
[ ] M+ 5, CE, MR → 5,00

MODO CIENTÍFICO:
[ ] 2 + 3 × 4 = → 14 (não 20 — ordem de operações)
[ ] sin(0) = → 0,00
[ ] cos(0) = → 1,00
[ ] log(100) = → 2,00
[ ] 5! = → 120

MODO PROGRAMADOR:
[ ] 31 DEC → 1F HEX, 37 OCT, 11111 BIN (simultâneo)
[ ] Clicar bit 0 → 30 DEC, 1E HEX
[ ] 5 AND 3 = → 1
[ ] 5 OR 3 = → 7
[ ] 5 XOR 3 = → 6
[ ] NOT 0 = → -1 (QWORD)

MODO GRÁFICO:
[ ] f(x) = sen(x) → senoide plotada
[ ] g(x) = x^2 → parábola plotada
[ ] Zoom com scroll funciona

MODO DATA:
[ ] 01/01/2020 até 13/03/2026 → 6 anos, 2 meses, 12 dias
[ ] 01/01/2024 + 13 meses → 01/02/2025

CONVERSORES (amostra):
[ ] 1 metro = 100 centímetros
[ ] 0 Celsius = 32 Fahrenheit
[ ] 1 kg = 2,20462 libras
[ ] 1 GB = 1024 MB
[ ] 1 grau = 0,017453 radianos

TEMAS:
[ ] Escuro → Claro → Azul → Verde → Rosa → Roxo (todas as cores mudam)

ATALHOS:
[ ] Ctrl+1 → Padrão | Ctrl+2 → Científica | Ctrl+3 → Gráfica
[ ] Ctrl+4 → Programador | Ctrl+H → histórico
```

---

## RELATÓRIO FINAL DO AGENTE

```
╔══════════════════════════════════════════════╗
║     CALCULADORA WINDOWS PRO — COMPLETO       ║
╠══════════════════════════════════════════════╣
║ Arquivos criados      : 40                   ║
║ Linhas de código      : ~4.500               ║
║ Compilação            : ✅ 0 erros            ║
║ JAR gerado            : ✅                    ║
╠══════════════════════════════════════════════╣
║ MODOS                                        ║
║  Padrão               : ✅                    ║
║  Científico           : ✅                    ║
║  Gráfico (JFreeChart) : ✅                    ║
║  Programador          : ✅                    ║
║  Datas                : ✅                    ║
╠══════════════════════════════════════════════╣
║ CONVERSORES (13)      : ✅ todos funcionando  ║
║ TEMAS (6)             : ✅ Escuro Claro Azul  ║
║                           Verde Rosa Roxo    ║
╠══════════════════════════════════════════════╣
║ Para executar:                               ║
║ mvn exec:java                                ║
║ ou:                                          ║
║ java -jar target/calculadora-windows-        ║
║      2.0-jar-with-dependencies.jar           ║
╚══════════════════════════════════════════════╝
```
