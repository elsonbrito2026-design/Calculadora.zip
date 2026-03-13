---
name: java-windows-calculator-pro
description: >
  Skill completa para construir um clone fiel da Calculadora do Windows 11 em Java Swing.
  Cobre TODOS os modos: Padrão, Científica, Gráfica, Programador, Cálculo de Datas,
  e todos os conversores (Moeda, Volume, Comprimento, Peso, Temperatura, Energia, Área,
  Velocidade, Tempo, Potência, Dados, Pressão, Ângulo). Inclui sistema de 6 temas visuais,
  painel lateral de histórico/memória, arquitetura MVVM em Java e gráficos com JFreeChart.
  Use este skill SEMPRE que o usuário pedir calculadora Windows Java, clone calculadora,
  modos de calculadora ou conversores de unidade em Java Swing.
---

# 🧮 Java Windows Calculator PRO — SKILL Completa

## Referência Oficial
- Repositório: `github.com/microsoft/calculator` (MIT License)
- Arquitetura: `docs/ApplicationArchitecture.md` do repositório
- Linguagem alvo: **Java 17 + Swing + Maven**
- Biblioteca gráficos: **JFreeChart 1.5.4**

---

## 📐 ARQUITETURA — Baseada no ApplicationArchitecture.md da Microsoft

A calculadora Windows usa 3 camadas no Model. Replicar em Java:

```
┌─────────────────────────────────────────────────────────┐
│                        VIEW (Swing)                     │
│  CalculadoraView  │  PainelModo  │  PainelConversor     │
│  PainelGrafico   │  PainelData  │  PainelHistorico      │
└────────────────────────┬────────────────────────────────┘
                         │ eventos / callbacks
┌────────────────────────▼────────────────────────────────┐
│               VIEWMODEL (Controller/Presenter)          │
│  CalculadoraViewModel  │  ConversorViewModel            │
│  GraficoViewModel      │  DataViewModel                 │
└────────────────────────┬────────────────────────────────┘
                         │ comandos
┌────────────────────────▼────────────────────────────────┐
│                    MODEL (3 camadas)                    │
│  CalculadoraManager  →  CalcEngine  →  RatPack          │
│  (histórico/memória)   (operações)   (BigDecimal math)  │
│  ConversorModel      │  DataModel                       │
└─────────────────────────────────────────────────────────┘
```

---

## 📁 ESTRUTURA COMPLETA DE ARQUIVOS

```
calculadora-windows/
├── pom.xml
├── README.md
└── src/main/java/com/calculadora/
    ├── Main.java
    │
    ├── core/                          ← CalcManager layer (sem Swing)
    │   ├── RatPack.java               ← BigDecimal math engine
    │   ├── CalcEngine.java            ← Interpreta comandos, ordem de operações
    │   ├── CalculadoraManager.java    ← Histórico, memória, instâncias de engine
    │   ├── Historico.java             ← Lista de EntradaHistorico
    │   ├── Memoria.java               ← Banco MC/MR/M+/M-/MS com múltiplos slots
    │   └── EntradaHistorico.java      ← Record: expressao, resultado, timestamp
    │
    ├── converter/                     ← Todos os conversores (sem Swing)
    │   ├── ConversorBase.java         ← Interface base
    │   ├── ConversorMoeda.java
    │   ├── ConversorVolume.java
    │   ├── ConversorComprimento.java
    │   ├── ConversorPesoMassa.java
    │   ├── ConversorTemperatura.java
    │   ├── ConversorEnergia.java
    │   ├── ConversorArea.java
    │   ├── ConversorVelocidade.java
    │   ├── ConversorTempo.java
    │   ├── ConversorPotencia.java
    │   ├── ConversorDados.java
    │   ├── ConversorPressao.java
    │   └── ConversorAngulo.java
    │
    ├── viewmodel/                     ← Ponte Model ↔ View
    │   ├── CalculadoraViewModel.java  ← Padrão + Científica + Programador
    │   ├── GraficoViewModel.java      ← Parsing e avaliação de funções
    │   ├── ConversorViewModel.java    ← Delega para conversor correto
    │   └── DataViewModel.java         ← Cálculo de datas
    │
    ├── view/                          ← Tudo Swing
    │   ├── CalculadoraView.java       ← JFrame principal, navegação lateral
    │   ├── theme/
    │   │   └── EstiloTema.java        ← Enum 6 temas + aplicarTema()
    │   ├── components/
    │   │   ├── BotaoCalc.java         ← JButton customizado arredondado
    │   │   ├── DisplayPanel.java      ← Display de resultado + expressão
    │   │   ├── NavLateral.java        ← Menu hambúrguer + lista de modos
    │   │   └── PainelHistMem.java     ← Painel hist/memória deslizante
    │   ├── modos/
    │   │   ├── PainelPadrao.java      ← Grade padrão Windows
    │   │   ├── PainelCientifico.java  ← Grade científica expandida
    │   │   ├── PainelProgramador.java ← HEX/DEC/OCT/BIN + bitwise
    │   │   ├── PainelGrafico.java     ← Input de função + gráfico JFreeChart
    │   │   └── PainelData.java        ← DatePicker + cálculo diferença
    │   └── conversores/
    │       └── PainelConversor.java   ← Template genérico para todos os conversores
    │
    └── util/
        ├── Constantes.java
        └── FormataNumero.java
```

---

## 🎨 SISTEMA DE TEMAS — 6 TEMAS COMPLETOS

```java
public enum EstiloTema {
//  nome      fundo      botao      hover      pressed    igual      texto      textoSec   textoDisplay
    ESCURO ("Escuro",  "#1C1C1C","#323232","#3D3D3D","#4A4A4A","#0078D4","#FFFFFF","#A0A0A0","#FFFFFF"),
    CLARO  ("Claro",   "#F3F3F3","#E8E8E8","#D8D8D8","#C8C8C8","#0067C0","#000000","#555555","#000000"),
    AZUL   ("Azul",    "#003366","#004C99","#005CB8","#0069D0","#00AAFF","#FFFFFF","#CCE5FF","#FFFFFF"),
    VERDE  ("Verde",   "#1A3A1A","#2D5A2D","#3A703A","#478A47","#4CAF50","#AFFFAF","#C8FFC8","#CCFFCC"),
    ROSA   ("Rosa",    "#3D1A2E","#5C2A45","#7A3A5C","#8A4A6C","#E91E8C","#FFB6C1","#FFD6E0","#FFB6C1"),
    ROXO   ("Roxo",    "#1A0D33","#2E1A52","#3D2470","#4D3080","#7C4DFF","#E0C8FF","#EDE0FF","#E0C8FF");

    // Campos privados para cada cor
    // Getters: getNome(), getCorFundo(), getCorBotao(), getCorBotaoHover(),
    //          getCorBotaoPressed(), getCorIgual(), getCorTexto(),
    //          getCorTextoSec(), getCorTextoDisplay()

    /**
     * Propaga o tema recursivamente para todos os componentes do container.
     * Usa instanceof para aplicar cores específicas por tipo de componente.
     * Chama SwingUtilities.updateComponentTreeUI() ao final.
     */
    public void aplicarTema(Container raiz) { ... }

    /**
     * Retorna cor derivada do tema para a barra de bits do modo Programador.
     * Bit ativo = corIgual; bit inativo = corBotao.
     */
    public Color getCorBit(boolean ativo) { ... }
}
```

**Seletor de temas:** NavLateral contém botões de preview (círculo colorido + nome).
Ao clicar: `tema = novoTema; tema.aplicarTema(frame); frame.repaint();`

---

## 🖼️ LAYOUT JANELA PRINCIPAL

```
╔════════════════════════════════════════╗
║ ≡  Calculadora                  _ □ X ║  32px header custom
╠════════════════════════════════════════╣
║                                        ║
║  [NavLateral - 280px, oculto/visível]  ║  ← desliza sobre o conteúdo
║                                        ║
║  Padrão ▼                              ║  20px — dropdown modo
║                            3 + 12 =   ║  18px — expressão (alinhada direita)
║                               15,00   ║  48px bold — resultado
╠════════════════════════════════════════╣
║  [PainelModo ativo — troca via CardLayout] ║
╚════════════════════════════════════════╝
```

**Dimensões:** 320×500px padrão, 480×600px científica/programador, 680×560px gráfico
**Borda:** `setUndecorated(true)` + painel de título customizado com drag + botões fechar/min/max
**Redimensionável:** sim, mínimo 280×420px

---

## 📱 MODOS E SEUS LAYOUTS

### MODO PADRÃO (320×500)
```
[ MC ][ MR ][ M+ ][ M- ][ MS ]
[  % ][  CE][   C][  ⌫ ]
[ 1/x][ x² ][ √x ][  ÷ ]
[  7 ][  8 ][  9 ][  × ]
[  4 ][  5 ][  6 ][  − ]
[  1 ][  2 ][  3 ][  + ]
[+/- ][    0    ][  ,  ]
[          =          ]   ← 100% largura, cor destaque
```

### MODO CIENTÍFICO (480×600)
```
[DEG/RAD/GRAD toggle]
[ F-E][ ( ][ ) ][  MC][  MR]
[ 2ⁿᵈ][ π ][  e][  C ][  ⌫]
[x²  ][1/x][|x|][exp ][ mod]
[√x  ][(  ][  )][  n!][ ÷  ]
[sin ][cos][tan][  e^][  7 ][  8 ][  9 ][ ×  ]
[log ][ln ][10^][  x^][  4 ][  5 ][  6 ][ −  ]
[  ( ][  )][[  ][ Ans][  1 ][  2 ][  3 ][ +  ]
                        [+/- ][  0 ][  ,  ]
                        [          =        ]
```

### MODO PROGRAMADOR (480×600)
```
[ HEX ][ DEC ][ OCT ][ BIN ]  ← toggle base
[ QWORD ][ DWORD ][ WORD ][ BYTE ]  ← toggle tamanho

Representação em 4 bases (atualiza em tempo real):
HEX:  0000 0000 0000 001F
DEC:  31
OCT:  0000 0037
BIN:  0000 0000 0001 1111

Barra de bits (64 bits clicáveis individualmente):
[63..48][47..32][31..16][15..0]

[ AND ][ OR  ][ XOR ][ NOT ][ LSFT][ RSFT]
[ MOD ][ CE  ][  C  ][  ⌫  ][  ÷  ]
[  A  ][  B  ][  C  ][  7  ][  8  ][  9  ][  × ]
[  D  ][  E  ][  F  ][  4  ][  5  ][  6  ][  − ]
                      [  1  ][  2  ][  3  ][  + ]
                      [  ±  ][  0  ]           [=]
```

### MODO GRÁFICO (680×560)
```
╔══════════════════════╦═══════════════════════════╗
║ f(x) = [__________] ║                           ║
║ [ + Adicionar ]      ║   ÁREA DO GRÁFICO         ║
║                      ║   (JFreeChart XYPlot)     ║
║ Funções ativas:      ║                           ║
║ ● f(x) = sen(x) [×] ║   Zoom: scroll mouse      ║
║ ● g(x) = x²    [×] ║   Pan: arrastar            ║
║                      ║   Grade: Ctrl+G            ║
║ [Configurações]      ║                           ║
╚══════════════════════╩═══════════════════════════╝
```
Suporta: `sen(x)`, `cos(x)`, `tan(x)`, `log(x)`, `ln(x)`, `x^n`, `√(x)`, `|x|`, constantes `π` e `e`

### MODO DATA
```
Calcular diferença entre datas:
[ Data Inicial: ][DD/MM/AAAA ▼]
[ Data Final:   ][DD/MM/AAAA ▼]
Diferença: 3 anos, 2 meses, 15 dias

Adicionar/Subtrair:
[ Data de entrada: ][DD/MM/AAAA]
[ Anos ][____] [ Meses ][____] [ Dias ][____]
[ + Adicionar ] [ − Subtrair ]
Resultado: 15/07/2027
```

---

## 🔄 CONVERSORES — TODOS OS 13

### Template PainelConversor.java (reutilizado por todos):
```
╔══════════════════════════════════╗
║  🔄 Conversor de [Tipo]          ║
╠══════════════════════════════════╣
║  [Unidade De ▼]  [Unidade Para ▼]║
║  [__________________] ← entrada  ║
║  [__________________] ← resultado║
║                                  ║
║  Lista rápida (todas as unidades)║
║  ┌──────────┬──────────────────┐ ║
║  │ 1 metro  │ = 100 centímetros│ ║
║  │ 1 metro  │ = 0,001 km       │ ║
║  └──────────┴──────────────────┘ ║
╚══════════════════════════════════╝
```

### Unidades por conversor:

**Moeda:** USD, BRL, EUR, GBP, JPY, CNY, CAD, AUD, CHF, MXN, ARS, CLP, COP, PEN
*(taxa fixa na versão offline; API Exchange Rate opcional)*

**Volume:** mililitro, litro, metro³, centímetro³, galão(US), galão(UK), pinta, xícara, fl.oz, barril

**Comprimento:** milímetro, centímetro, metro, quilômetro, polegada, pé, jarda, milha, milha náutica, ano-luz

**Peso/Massa:** micrograma, miligrama, grama, quilograma, tonelada métrica, libra, onça, pedra, tonelada curta, tonelada longa

**Temperatura:** Celsius, Fahrenheit, Kelvin, Rankine, Réaumur

**Energia:** joule, quilojoule, caloria, quilocaloria, watt-hora, quilowatt-hora, elétron-volt, BTU, Therm

**Área:** milímetro², centímetro², metro², quilômetro², hectare, polegada², pé², jarda², milha², acre

**Velocidade:** m/s, km/h, mph, nó, Mach, pé/s, velocidade da luz

**Tempo:** nanossegundo, microssegundo, milissegundo, segundo, minuto, hora, dia, semana, mês, ano, década, século

**Potência:** watt, quilowatt, megawatt, gigawatt, cavalo-vapor (CV), horsepower (HP), BTU/hora, cal/segundo

**Dados:** bit, byte, kilobyte, megabyte, gigabyte, terabyte, petabyte, kibibyte, mebibyte, gibibyte, tebibyte

**Pressão:** pascal, kilopascal, megapascal, bar, milibar, atm, mmHg (torr), psi, kgf/cm²

**Ângulo:** grau, radiano, gradiano, minuto de arco, segundo de arco, volta completa

---

## ⚙️ CORE ENGINE — Regras de Cálculo

### RatPack.java (BigDecimal math):
```java
// NUNCA usar double ou float para cálculos
// Usar MathContext.DECIMAL128 para precisão
private static final MathContext MC = MathContext.DECIMAL128;
private static final int ESCALA = 15; // casas para arredondamento final

// Operações que RatPack deve suportar:
BigDecimal soma(BigDecimal a, BigDecimal b)
BigDecimal subtrai(BigDecimal a, BigDecimal b)
BigDecimal multiplica(BigDecimal a, BigDecimal b)
BigDecimal divide(BigDecimal a, BigDecimal b)        // lança ArithmeticException se b=0
BigDecimal potencia(BigDecimal base, int exp)
BigDecimal raizQuadrada(BigDecimal n)               // usa sqrt() do Java 9+
BigDecimal inverso(BigDecimal n)                    // 1/n
BigDecimal percentual(BigDecimal n, BigDecimal base) // n% de base (contextual)
BigDecimal modulo(BigDecimal a, BigDecimal b)
// Funções científicas (converter para double apenas para trig):
BigDecimal seno(BigDecimal rad)
BigDecimal cosseno(BigDecimal rad)
BigDecimal tangente(BigDecimal rad)
BigDecimal logaritmo(BigDecimal n)
BigDecimal logNatural(BigDecimal n)
BigDecimal fatorial(int n)                          // lança para n>20
```

### CalcEngine.java — Ordem de Operações:
- **Modo Padrão:** avaliação imediata (como operadora)
- **Modo Científico:** respeita precedência PEMDAS/BODMAS
- Usa pilha de operadores (Shunting-Yard algorithm de Dijkstra)

### CalculadoraManager.java:
- Mantém instância separada de CalcEngine por modo
- Gerencia histórico global (máx 200 entradas)
- Gerencia memória (máx 5 slots nomeados)
- Evento de mudança de modo: salva estado, restaura ao voltar

---

## 🗂️ NAVEGAÇÃO LATERAL (NavLateral.java)

```
╔══════════════════════╗
║  Calculadora         ║
╠══════════════════════╣
║  CALCULADORA         ║
║  > Padrão       ✓   ║  ← checkmark no modo ativo
║    Científica        ║
║    Gráfica           ║
║    Programador       ║
║    Data              ║
╠══════════════════════╣
║  CONVERSOR           ║
║    Moeda             ║
║    Volume            ║
║    Comprimento       ║
║    Peso/Massa        ║
║    Temperatura       ║
║    Energia           ║
║    Área              ║
║    Velocidade        ║
║    Tempo             ║
║    Potência          ║
║    Dados             ║
║    Pressão           ║
║    Ângulo            ║
╠══════════════════════╣
║  TEMAS               ║
║  ⬤ Escuro            ║  ← círculo com cor preview
║  ⬤ Claro             ║
║  ⬤ Azul              ║
║  ⬤ Verde             ║
║  ⬤ Rosa              ║
║  ⬤ Roxo              ║
╚══════════════════════╝
```

Animação: slide suave 300ms usando `javax.swing.Timer` + interpolação linear.
Clique fora do painel: fecha automaticamente.

---

## 🔑 ATALHOS DE TECLADO

### Globais:
| Tecla | Ação |
|-------|------|
| Ctrl+1 | Modo Padrão |
| Ctrl+2 | Modo Científico |
| Ctrl+3 | Modo Gráfico |
| Ctrl+4 | Modo Programador |
| Ctrl+5 | Cálculo de Datas |
| Alt+1..9 | Conversores |
| Ctrl+H | Abrir/fechar Histórico |
| Ctrl+M | Abrir/fechar Memória |

### Modo Padrão/Científico:
| Tecla | Ação |
|-------|------|
| 0–9 | Dígitos |
| . ou , | Decimal |
| + - * / | Operadores |
| Enter / = | Igual |
| Backspace | ⌫ |
| Esc | C (limpar tudo) |
| Delete | CE |
| F9 | +/− |
| % | Percentagem |
| r | √x |
| @ | 1/x |
| q | x² |
| s | sen |
| o | cos |
| t | tan |
| l | log |
| n | ln |

### Modo Programador:
| Tecla | Ação |
|-------|------|
| F5 | HEX |
| F6 | DEC |
| F7 | OCT |
| F8 | BIN |
| A–F | Dígitos hex |
| & | AND |
| \| | OR |
| ^ | XOR |
| ~ | NOT |

---

## 📦 pom.xml — Dependências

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
    <!-- Gráficos para modo Gráfico -->
    <dependency>
      <groupId>org.jfree</groupId>
      <artifactId>jfreechart</artifactId>
      <version>1.5.4</version>
    </dependency>
    <!-- Expressões matemáticas para modo Gráfico -->
    <dependency>
      <groupId>net.objecthunter</groupId>
      <artifactId>exp4j</artifactId>
      <version>0.4.8</version>
    </dependency>
  </dependencies>

  <build>
    <plugins>
      <plugin>
        <groupId>org.codehaus.mojo</groupId>
        <artifactId>exec-maven-plugin</artifactId>
        <version>3.1.0</version>
      </plugin>
      <!-- Gera JAR executável com dependências -->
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
        <executions>
          <execution>
            <id>make-assembly</id>
            <phase>package</phase>
            <goals><goal>single</goal></goals>
          </execution>
        </executions>
      </plugin>
    </plugins>
  </build>
</project>
```

---

## 📝 PADRÃO DE COMENTÁRIOS

### Cabeçalho obrigatório em cada arquivo:
```java
/**
 * ════════════════════════════════════════════════════════════════
 * CALCULADORA WINDOWS PRO — Java Swing Edition
 * Referência: github.com/microsoft/calculator (MIT License)
 * ════════════════════════════════════════════════════════════════
 *
 * Arquivo   : NomeClasse.java
 * Camada    : [Core/Converter/ViewModel/View/Util]
 * Descrição : [Responsabilidade em 1-2 linhas]
 *
 * @author   [Nome]
 * @version  2.0
 * @since    2024
 * ════════════════════════════════════════════════════════════════
 */
```

### Javadoc obrigatório em todo método público.
### Comentário `// FIXME:` para limitações conhecidas.
### Comentário `// NOTE:` para decisões de design não-óbvias.

---

## ✅ DEFINITION OF DONE

- [ ] `mvn package` gera JAR executável sem erros
- [ ] Janela abre com título "Calculadora" e header customizado
- [ ] Menu hambúrguer abre/fecha com animação slide
- [ ] Todos os 5 modos de calculadora funcionam
- [ ] Todos os 13 conversores funcionam (com pelo menos 5 unidades cada)
- [ ] Gráfico plota `sen(x)`, `cos(x)` e `x²` corretamente
- [ ] Modo Programador: HEX, DEC, OCT, BIN se atualizam em tempo real
- [ ] Barra de bits: clicar em bit inverte e atualiza o valor
- [ ] 6 temas mudam TODAS as cores instantaneamente
- [ ] Cálculo `1/3 * 3 = 1` (BigDecimal, sem 0.9999...)
- [ ] Histórico persiste ao trocar de modo
- [ ] Memória com 5 slots funciona (M1..M5)
- [ ] Todos os atalhos de teclado documentados funcionam
- [ ] Divisão por zero: mensagem amigável, não exception
- [ ] Redimensionar janela não quebra o layout

---

## 🚫 ERROS FATAIS — NUNCA FAÇA

| ❌ Proibido | ✅ Correto |
|------------|-----------|
| `double` em qualquer cálculo | `BigDecimal` com `MathContext.DECIMAL128` |
| Lógica de cálculo na View | Somente no Core |
| Cores hardcoded fora de EstiloTema | `tema.getCorXxx()` sempre |
| `new Thread()` para UI | `SwingUtilities.invokeLater()` sempre |
| `System.out.println()` para debug | `java.util.logging.Logger` |
| Modo Gráfico sem exp4j | Usar exp4j para parsear `f(x)` |
| Conversores com double | `BigDecimal` com escala adequada |
| Um único ActionListener gigante | Um controller por modo |