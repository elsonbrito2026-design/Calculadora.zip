# 🚀 GUIA DE PLATAFORMAS — Calculadora Windows PRO

## ══════════════════════════════════════════════
## 🔬 ANTIGRAVITY (Melhor opção — autônomo)
## ══════════════════════════════════════════════

**Setup:**
1. Carregue `SKILL/SKILL.md` → aba Skills do projeto
2. Carregue `agentes/AGENTE_ANTIGRAVITY.md` → instrução do agente
3. Mensagem inicial:

```
Execute as 8 fases do AGENTE_ANTIGRAVITY.md para construir o projeto
calculadora-windows completo. Siga a ordem das fases, valide compilação
após cada fase, e gere o relatório final de validação.
```

O agente cria os 40 arquivos autonomamente, valida cada fase e entrega o JAR.

---

## ══════════════════════════════════════════════
## 💬 CHATGPT-4o (Em partes para economizar tokens)
## ══════════════════════════════════════════════

**Parte 1** — Cole o PROMPT_MESTRE.md inteiro. Peça só os primeiros arquivos:
```
[PROMPT_MESTRE completo]
Comece gerando: pom.xml, Constantes.java, FormataNumero.java, EstiloTema.java,
e todos os arquivos do pacote core/ (6 arquivos). Confirme cada um com ✓.
```

**Parte 2:**
```
Continue. Gere todos os 13 conversores do pacote converter/
(ConversorBase + 13 implementações). Confirme cada um com ✓.
```

**Parte 3:**
```
Continue. Gere os 4 ViewModels e os 4 componentes base da view
(BotaoCalc, DisplayPanel, NavLateral, PainelHistMem). Confirme cada um.
```

**Parte 4:**
```
Continue. Gere os 5 painéis de modo (Padrao, Cientifico, Programador,
Grafico, Data) e PainelConversor.java. Confirme cada um.
```

**Parte 5:**
```
Finalize com CalculadoraView.java e Main.java.
Depois execute uma revisão checando:
1. BigDecimal em todo cálculo (sem double)
2. Todos 6 temas com aplicarTema() recursivo
3. Shunting-Yard no modo Científico
4. 64 bits clicáveis no Programador
5. exp4j no modo Gráfico
```

---

## ══════════════════════════════════════════════
## ♊ GEMINI PRO (Contexto longo — tudo de uma vez)
## ══════════════════════════════════════════════

Cole o PROMPT_MESTRE.md completo. Gemini Pro 1.5 suporta o contexto.
Adicione ao final:

```
Gere todos os 40 arquivos em sequência. Se precisar pausar, continue
de onde parou na próxima mensagem. Não repita arquivos já gerados.
Confirme cada arquivo com: ✓ NomeArquivo.java — X linhas
```

Se travar:
```
Continue a partir de [último arquivo confirmado]. Não repita os anteriores.
```

---

## ══════════════════════════════════════════════
## ⚡ BOLT (Projeto completo de uma vez)
## ══════════════════════════════════════════════

Cole o PROMPT_MESTRE.md e adicione ao final:
```
Crie como projeto Maven com toda a estrutura de pastas.
Use Java 17. Inclua jfreechart 1.5.4 e exp4j 0.4.8 no pom.xml.
Garanta que mvn package gere um JAR executável.
```

Bolt cria a estrutura de diretórios e todos os arquivos automaticamente.
Você pode fazer download do projeto como ZIP direto da interface.

---

## ══════════════════════════════════════════════
## 🐛 TROUBLESHOOTING
## ══════════════════════════════════════════════

| Problema | Causa | Solução |
|----------|-------|---------|
| Tema não aplica em todos os botões | aplicarTema() não recursivo | Usar `for(Component c : container.getComponents())` recursivamente |
| Botões com cantos retos | paintComponent não sobrescrito | Garantir `setOpaque(false)` + `super.paintComponent(g)` APÓS o fill |
| 1/3 * 3 = 0.9999... | Usando double | Trocar por `BigDecimal` com `MathContext.DECIMAL128` |
| Modo Científico: 2+3×4=20 | Sem Shunting-Yard | Implementar algoritmo de Dijkstra no CalcEngine |
| Gráfico não plota | exp4j não configurado | `Expression e = new ExpressionBuilder(funcao).variable("x").build()` |
| Bits não clicáveis | MouseListener não no label | Adicionar `addMouseListener()` em cada `JLabel` do grid de bits |
| Programador: bases não sincronizam | DocumentListener em loop | Usar flag `boolean atualizando` para evitar recursão |
| NavLateral não desliza | Timer não configurado | `new javax.swing.Timer(10, e -> { x += delta; setLocation(x, 0); })` |
| Conversor de temperatura errado | Usando fator multiplicativo | Celsius→Fahrenheit = `°C × 9/5 + 32` (fórmula, não fator) |
| JAR não executa | Sem manifest no assembly | Verificar `<mainClass>` no maven-assembly-plugin |
| NPE ao trocar de modo | ViewModel não inicializado | Inicializar todos ViewModels no construtor de CalculadoraView |

---

## ══════════════════════════════════════════════
## 📊 COMPARATIVO DE PLATAFORMAS
## ══════════════════════════════════════════════

| Plataforma | Tokens Input | Autonomia | Resultado Esperado |
|------------|-------------|-----------|-------------------|
| Antigravity | ~2.000 | ✅ Total | 40 arquivos + JAR |
| Gemini Pro | ~3.500 | 🔶 Semi | 40 arquivos (em partes) |
| ChatGPT-4o | ~6.000 | 🔶 Semi | 40 arquivos (5 partes) |
| Bolt | ~3.000 | ✅ Total | Projeto ZIP download |

---

## ══════════════════════════════════════════════
## 📦 RESUMO DO QUE SERÁ GERADO
## ══════════════════════════════════════════════

```
40 arquivos Java
 5 modos de calculadora (Padrão, Científico, Gráfico, Programador, Data)
13 conversores de unidade
 6 temas visuais
 1 JAR executável

Dependências:
  • JFreeChart 1.5.4  → modo Gráfico
  • exp4j 0.4.8       → parsing de f(x)
  • Java 17           → records, sealed classes
  • Maven 3.8+        → build + empacotamento

Para executar após build:
  mvn exec:java
  ou
  java -jar target/calculadora-windows-2.0-jar-with-dependencies.jar
```
