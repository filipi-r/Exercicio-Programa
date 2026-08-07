# Exercicio-Programa (Removendo Ilhas de Lixo)

🇺🇸 [Read in English](README.md)

Projeto pessoal de estudo. É uma reimplementação em **Java** de um exercício universitário ("EP1 - Removendo Ilhas de Lixo"), originalmente proposto em **C** para a disciplina de *Introdução à Análise de Algoritmos* (Sistemas de Informação, Universidade de São Paulo). O problema algorítmico foi resolvido propositalmente em Java em vez de C, como exercício para praticar **Java**, **Maven**, **JUnit** (testes unitários) e **PITest** (teste de mutação) — ferramentas que também serão usadas mais adiante em um projeto de Iniciação Científica.

> Este projeto não é uma entrega da disciplina — o enunciado original exigia C. Este repositório é uma reimplementação autônoma, usada puramente como exercício de aprendizado das ferramentas Java citadas acima.

## O problema

Drones de limpeza oceânica escaneiam regiões do oceano e reportam os dados em formato de matriz, onde cada célula representa a altura do lixo acumulado naquele metro quadrado. O valor `0` indica mar (sem lixo); qualquer valor maior que `0` indica lixo acumulado. Duas células fazem parte da mesma "ilha de lixo" se estiverem conectadas horizontalmente ou verticalmente (não em diagonal).

Para uma região escaneada, o programa deve:

1. **Identificar todas as ilhas de lixo distintas** na matriz (um problema de flood-fill / componentes conexos).
2. **Calcular a profundidade de contêiner necessária para cada ilha** — os contêineres têm base fixa de 2m × 3m (6 m²), então a profundidade necessária é a soma das alturas das células da ilha dividida por 6, truncada para inteiro (arredondada para 1 caso o resultado fique entre `0 < r < 1`, já que uma ilha sempre precisa de alguma profundidade para ser transportada).
3. **Encontrar uma combinação de ilhas cujas profundidades somem exatamente** uma capacidade total de contêiner informada — um problema de **soma de subconjuntos** (subset-sum), resolvido com programação dinâmica.

### Entrada

O programa lê:
1. A profundidade total do contêiner (inteiro).
2. O número de linhas da matriz.
3. O número de colunas da matriz.
4. O caminho de um arquivo `.txt` contendo a matriz (valores separados por espaço).

### Saída

O programa imprime na saída padrão:
1. O número total de ilhas encontradas.
2. A profundidade de cada ilha, separadas por espaço (a ordem não importa).
3. Uma combinação de profundidades que some exatamente a capacidade do contêiner — ou `Nao ha resposta valida!` caso não exista tal combinação.

### Exemplo

Matriz de entrada (`arquivo.txt`):

```
2 3 0 1
1 0 0 2
0 0 12 0
```

Executando com profundidade de contêiner `4`, `3` linhas e `4` colunas, o resultado é:

```
3
1 1 2
2 1 1
```

(3 ilhas encontradas, com profundidades 1, 1 e 2; a combinação `1 + 1 + 2 = 4` preenche o contêiner exatamente.)

## Estrutura do projeto

```
Exercicio-Programa/
├── pom.xml                          # Arquivo de projeto Maven (Java 17, JUnit 5, plugin do PITest)
└── src/
    ├── main/
    │   ├── java/com/ep1/
    │   │   ├── EP1.java             # Ponto de entrada: parsing dos argumentos, orquestra todo o fluxo
    │   │   ├── Celula.java          # Representa uma célula da matriz (altura do lixo / flag de ilha)
    │   │   ├── Ilha.java            # Representa uma ilha de lixo; monta via flood-fill e calcula sua profundidade
    │   │   ├── Mochila.java         # Resolve o subset-sum ("Mochila") que preenche o contêiner exatamente
    │   │   └── LeitorArquivo.java   # Lê a matriz de entrada a partir de um arquivo .txt
    │   └── resources/
    │       ├── arquivosTeste/       # Matrizes de entrada de exemplo usadas nos testes
    │       └── saidasEsperadas/     # Saídas esperadas correspondentes a cada entrada de exemplo
    └── test/
        └── java/com/ep1/
            ├── QuantidadeIlhasTest.java     # Testes JUnit para detecção/contagem de ilhas
            ├── ListaProfundidadesTest.java  # Testes JUnit para o cálculo de profundidade
            └── ResultadoMochilaTest.java    # Testes JUnit para a lógica de subset-sum (preenchimento do contêiner)
```

## Clonando o projeto

```bash
git clone https://github.com/filipi-r/Exercicio-Programa.git
cd Exercicio-Programa
```

Também é possível baixar o projeto como ZIP pelo GitHub (**Code → Download ZIP**) e extraí-lo localmente.

## Requisitos

- **JDK 17** ou superior
- **Maven** (3.6+)

## Compilando

Por ser um projeto Maven, as dependências (JUnit, PITest) são resolvidas automaticamente — não é necessária nenhuma configuração manual além de ter o Maven e um JDK instalados.

Compilar o projeto:

```bash
mvn compile
```

Ou gerar um JAR executável:

```bash
mvn package
```

## Executando

Depois do `mvn compile`, é possível rodar o programa diretamente com o classpath do `exec` do Maven, ou usando as classes compiladas em `target/classes`:

```bash
mvn compile exec:java -Dexec.mainClass="com.ep1.EP1" -Dexec.args="4 3 4 src/main/resources/arquivosTeste/arquivo1.txt"
```

Ou, após o `mvn package`, executando as classes compiladas diretamente:

```bash
java -cp target/classes com.ep1.EP1 4 3 4 src/main/resources/arquivosTeste/arquivo1.txt
```

Argumentos, em ordem: `<profundidade_container> <linhas> <colunas> <caminho_do_arquivo_de_entrada>`.

## Executando os testes (JUnit)

```bash
mvn test
```

Isso roda a suíte de testes JUnit 5, cobrindo a detecção de ilhas, o cálculo de profundidade e a lógica de preenchimento do contêiner (subset-sum), usando os arquivos de exemplo em `src/main/resources/`.

## Executando teste de mutação (PITest)

O [PITest](https://pitest.org/) verifica o quão boa é a suíte de testes de fato, introduzindo pequenas mutações no código e checando se os testes conseguem detectá-las (um mutante "killed" significa que os testes pegaram a mudança; um mutante "survived" significa que não pegaram).

```bash
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

Um relatório HTML de cobertura de mutação será gerado em `target/pit-reports/`.

## Autor

Desenvolvido por [filipi-r](https://github.com/filipi-r), com base no enunciado original ("EP1 - Removendo Ilhas de Lixo") de Lucas Leão Ferreira Barbosa, proposto para a disciplina de Introdução à Análise de Algoritmos da EACH-USP (professor Marcos Lordello Chaim).
