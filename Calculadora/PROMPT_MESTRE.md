# PROMPT MESTRE — Calculadora Windows PRO em Java
# Cole este conteúdo integralmente no ChatGPT / Gemini / Bolt / Antigravity
# ≈ 1.400 tokens — otimizado para máxima densidade de informação
# ══════════════════════════════════════════════════════════════════

Você é um engenheiro Java Swing sênior. Construa um **clone completo e fiel da Calculadora
do Windows 11** em Java, baseado na arquitetura do repositório github.com/microsoft/calculator.

---

## REFERÊNCIA TÉCNICA (microsoft/calculator)

A arquitetura real do projeto tem 3 camadas no Model:
- **RatPack** → matemática de precisão arbitrária (= BigDecimal no Java)
- **CalcEngine** → interpreta comandos, aplica ordem de operações
- **CalculadoraManager** → histórico, memória, instâncias por modo

ViewModels separados por funcionalidade:
- `CalculadoraViewModel` → Padrão, Científica, Programador
- `GraficoViewModel` → parsing e avaliação de funções
- `ConversorViewModel` → delega para 13 conversores

---

## ESTRUTURA DE ARQUIVOS (CRIE TODOS)

```
src/main/java/com/calculadora/
├── Main.java
├── core/
│   ├── RatPack.java              ← BigDecimal, MathContext.DECIMAL128
│   ├── CalcEngine.java           ← Shunting-Yard para precedência
│   ├── CalculadoraManager.java   ← histórico (200), memória (5 slots)
│   ├── Historico.java
│   ├── Memoria.java
│   └── EntradaHistorico.java     ← record
├── converter/
│   ├── ConversorBase.java        ← interface: converter(BigDecimal, String, String)
│   ├── ConversorMoeda.java       ← USD BRL EUR GBP JPY CNY CAD AUD CHF 10+
│   ├── ConversorVolume.java      ← ml L m³ galão pinta xícara barril 10+
│   ├── ConversorComprimento.java ← mm cm m km pol pé jarda milha 10+
│   ├── ConversorPesoMassa.java   ← µg mg g kg ton lb oz pedra 10+
│   ├── ConversorTemperatura.java ← Celsius Fahrenheit Kelvin Rankine Réaumur
│   ├── ConversorEnergia.java     ← J kJ cal kcal Wh kWh eV BTU Therm
│   ├── ConversorArea.java        ← mm² cm² m² km² ha pol² pé² jarda² milha² acre
│   ├── ConversorVelocidade.java  ← m/s km/h mph nó Mach pé/s vel.luz
│   ├── ConversorTempo.java       ← ns µs ms s min h dia semana mês ano século
│   ├── ConversorPotencia.java    ← W kW MW GW CV HP BTU/h cal/s
│   ├── ConversorDados.java       ← bit byte KB MB GB TB PB KiB MiB GiB TiB
│   ├── ConversorPressao.java     ← Pa kPa MPa bar mbar atm mmHg psi kgf/cm²
│   └── ConversorAngulo.java      ← grau rad grad min-arco seg-arco volta
├── viewmodel/
│   ├── CalculadoraViewModel.java
│   ├── GraficoViewModel.java     ← usa exp4j para parsear f(x)
│   ├── ConversorViewModel.java
│   └── DataViewModel.java        ← LocalDate, Period, DateTimeFormatter
├── view/
│   ├── CalculadoraView.java      ← JFrame principal + CardLayout
│   ├── theme/EstiloTema.java     ← enum 6 temas + aplicarTema()
│   ├── components/
│   │   ├── BotaoCalc.java        ← paintComponent com RoundRectangle2D
│   │   ├── DisplayPanel.java     ← expressão 18px + resultado 48px bold
│   │   ├── NavLateral.java       ← menu hambúrguer, slide 300ms
│   │   └── PainelHistMem.java    ← tabs Histórico / Memória
│   ├── modos/
│   │   ├── PainelPadrao.java
│   │   ├── PainelCientifico.java
│   │   ├── PainelProgramador.java ← toggle HEX/DEC/OCT/BIN + 64 bits clicáveis
│   │   ├── PainelGrafico.java    ← JFreeChart XYPlot + input f(x)
│   │   └── PainelData.java       ← JSpinner dates + diferença
│   └── conversores/PainelConversor.java ← template genérico reutilizado 13x
└── util/
    ├── Constantes.java
    └── FormataNumero.java
```

---

## SISTEMA DE TEMAS (6 — TODOS OBRIGATÓRIOS)

```java
public enum EstiloTema {
    ESCURO("Escuro", "#1C1C1C","#323232","#3D3D3D","#4A4A4A","#0078D4","#FFFFFF","#A0A0A0"),
    CLARO ("Claro",  "#F3F3F3","#E8E8E8","#D8D8D8","#C8C8C8","#0067C0","#000000","#555555"),
    AZUL  ("Azul",   "#003366","#004C99","#005CB8","#0069D0","#00AAFF","#FFFFFF","#CCE5FF"),
    VERDE ("Verde",  "#1A3A1A","#2D5A2D","#3A703A","#478A47","#4CAF50","#AFFFAF","#C8FFC8"),
    ROSA  ("Rosa",   "#3D1A2E","#5C2A45","#7A3A5C","#8A4A6C","#E91E8C","#FFB6C1","#FFD6E0"),
    ROXO  ("Roxo",   "#1A0D33","#2E1A52","#3D2470","#4D3080","#7C4DFF","#E0C8FF","#EDE0FF");
    // (fundo, botao, hover, pressed, igual, texto, textoSec)
    // aplicarTema(Container c) — propaga recursivamente, chama repaint()
}
```

---

## LAYOUTS EXATOS DOS 5 MODOS

### PADRÃO:
```
[MC][MR][M+][M-][MS]          ← row memória, cinza escuro
[ %][CE][ C][⌫ ]              ← row controle
[1/x][x²][√x][ ÷]
[ 7][ 8][ 9][ ×]
[ 4][ 5][ 6][ −]
[ 1][ 2][ 3][ +]
[±][  0  ][ ,]
[       =      ]               ← 100% largura, cor destaque
```

### CIENTÍFICO (adiciona acima do padrão):
```
[DEG|RAD|GRAD]                 ← toggle angular
[F-E][(][)]  [MC][MR]
[2nd][π][e]  [C ][⌫ ]
[x²][1/x][|x|][exp][mod]
[√x][sin][cos][tan][e^x]      [7][8][9][×]
[x^][log][ln][10^][n!]        [4][5][6][−]
                               [1][2][3][+]
                               [±][ 0 ][,]
                               [       =  ]
```

### PROGRAMADOR:
```
[HEX][DEC][OCT][BIN]          ← toggle base (ativo = cor destaque)
[QWORD][DWORD][WORD][BYTE]    ← toggle tamanho

Display multi-base (atualiza em tempo real):
  HEX  0000 0000 0000 001F
  DEC  31
  OCT  0000 0037
  BIN  0001 1111

Barra 64 bits (clicáveis para inverter):
[63-48] [47-32] [31-16] [15-0]

[AND][OR][XOR][NOT][LSFT][RSFT]
[MOD][CE][C][⌫][ ÷]
[A][B][C][7][8][9][×]
[D][E][F][4][5][6][−]
       [1][2][3][+]
       [±][ 0 ][ =]
```

### GRÁFICO (janela expandida 680px):
```
Lado esquerdo:
  f(x) = [campo texto]  [Traçar]
  g(x) = [campo texto]  [Traçar]
  [+ Nova função]
  Lista de funções ativas (cor diferente por função)
  Funções suportadas: sen cos tan log ln x^ √ |x| π e

Lado direito:
  JFreeChart XYPlot — axes visíveis, grade, zoom por scroll
  Pan por arrastar, reset por duplo clique
```

### DATA:
```
Diferença entre datas:
  De: [JSpinner DD/MM/AAAA]  Até: [JSpinner DD/MM/AAAA]
  Resultado: X anos, Y meses, Z dias / W dias totais

Adicionar/Subtrair a uma data:
  Data: [JSpinner]  Anos:[__] Meses:[__] Dias:[__]
  [+ Adicionar] [− Subtrair]  →  Resultado: DD/MM/AAAA
```

---

## NAVEGAÇÃO LATERAL (NavLateral.java)

Largura: 280px. Aparece por cima com slide animado (Timer 300ms).
Estrutura de seções:
```
CALCULADORA: Padrão | Científica | Gráfica | Programador | Data
CONVERSOR: Moeda | Volume | Comprimento | Peso/Massa | Temperatura
           Energia | Área | Velocidade | Tempo | Potência
           Dados | Pressão | Ângulo
TEMAS: [●Escuro] [●Claro] [●Azul] [●Verde] [●Rosa] [●Roxo]
       (● = preview da cor destaque do tema)
```
Modo ativo tem checkmark ✓. Clique fora fecha o painel.

---

## CONVERSOR — INTERFACE GENÉRICA

`PainelConversor.java` é um template reutilizado pelos 13 conversores:
```
Título: "Conversor de [Tipo]"
[JComboBox unidade DE ▼]    [JComboBox unidade PARA ▼]
[JTextField entrada]  →  [JTextField resultado] (readonly)
Tabela de referência rápida (JTable scrollável):
  Coluna 1: "1 [unidadeDe]"  |  Coluna 2: "= X [unidadePara]"
```
`ConversorViewModel` recebe o tipo, seleciona o `ConversorBase` correto.
Atualização: `DocumentListener` no campo entrada (não `ActionListener`).

---

## REGRAS DE CÁLCULO

- `BigDecimal` com `MathContext.DECIMAL128` em TODOS os cálculos
- `RatPack` centraliza toda a matemática — `CalcEngine` só interpreta
- Modo Padrão: avaliação imediata (press + = press −, resultado parcial como operando)
- Modo Científico: Shunting-Yard para PEMDAS/BODMAS correto
- Modo Gráfico: `exp4j` para parsear e avaliar `f(x)` em loop de pontos
- Temperatura: fórmulas diretas (não tabela de fatores), ex: `°F = °C × 9/5 + 32`
- Divisão por zero: `"Não é possível dividir por zero"` no display
- Overflow: `"Resultado fora do limite"` no display

---

## ATALHOS DE TECLADO

```
GLOBAIS: Ctrl+1..5 = modos calc | Alt+1..9 = conversores
         Ctrl+H = histórico | Ctrl+M = memória
CALC:    0-9 .,  + - * /  Enter=igual  Backspace=⌫  Esc=C
         Del=CE  F9=±  %  r=√  @=1/x  q=x²  s=sin  o=cos  t=tan
PROG:    F5=HEX  F6=DEC  F7=OCT  F8=BIN  A-F=hex digits
         & = AND | = OR  ^ = XOR  ~ = NOT
```

---

## pom.xml

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>com.calculadora</groupId>
  <artifactId>calculadora-windows</artifactId>
  <version>2.0</version>
  <properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <exec.mainClass>com.calculadora.Main</exec.mainClass>
  </properties>
  <dependencies>
    <dependency>
      <groupId>org.jfree</groupId>
      <artifactId>jfreechart</artifactId>
      <version>1.5.4</version>
    </dependency>
    <dependency>
      <groupId>net.objecthunter</groupId>
      <artifactId>exp4j</artifactId>
      <version>0.4.8</version>
    </dependency>
  </dependencies>
  <build><plugins>
    <plugin>
      <groupId>org.codehaus.mojo</groupId>
      <artifactId>exec-maven-plugin</artifactId>
      <version>3.1.0</version>
    </plugin>
    <plugin>
      <artifactId>maven-assembly-plugin</artifactId>
      <version>3.6.0</version>
      <configuration>
        <archive><manifest>
          <mainClass>com.calculadora.Main</mainClass>
        </manifest></archive>
        <descriptorRefs>
          <descriptorRef>jar-with-dependencies</descriptorRef>
        </descriptorRefs>
      </configuration>
      <executions><execution>
        <id>make-assembly</id><phase>package</phase>
        <goals><goal>single</goal></goals>
      </execution></executions>
    </plugin>
  </plugins></build>
</project>
```

---

## CABEÇALHO DE ARQUIVO (todos os .java)

```java
/**
 * ═══════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Ref: github.com/microsoft/calculator (MIT License)
 * ═══════════════════════════════════════════════════════
 * Arquivo   : NomeClasse.java
 * Camada    : [Core|Converter|ViewModel|View|Util]
 * Descrição : [responsabilidade em 1-2 linhas]
 * @author   [nome]  @version 2.0  @since 2024
 * ═══════════════════════════════════════════════════════
 */
```
Javadoc em todo método público. Comentários inline em todo bloco não-trivial em português.

---

## ORDEM DE ENTREGA

Gere arquivo por arquivo, completo, sem omitir linhas:
1. pom.xml
2. util/Constantes.java + util/FormataNumero.java
3. view/theme/EstiloTema.java
4. core/RatPack.java → CalcEngine.java → EntradaHistorico.java → Historico.java → Memoria.java → CalculadoraManager.java
5. converter/ConversorBase.java → todos os 13 conversores (um por um)
6. viewmodel/ (todos os 4)
7. view/components/ (todos os 4)
8. view/modos/ (todos os 5)
9. view/conversores/PainelConversor.java
10. view/CalculadoraView.java
11. Main.java

Após cada arquivo confirme: "✓ [NomeArquivo.java] — [X linhas]"
Ao final: `mvn compile` deve passar com 0 erros.
NÃO use "// ... resto do código". Cada arquivo deve ser 100% completo.
