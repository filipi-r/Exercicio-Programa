# Exercicio-Programa (Garbage Island Remover)

🇧🇷 [Leia em Português](README.pt-br.md)

Personal study project. It's a **Java** reimplementation of a university assignment originally proposed in **C** for the *Introduction to Algorithm Analysis* course (Information Systems, University of São Paulo). The algorithmic problem was solved on purpose in Java instead of C, as an exercise to practice **Java**, **Maven**, **JUnit** (unit testing) and **PITest** (mutation testing) — tools that will also be used later during an undergraduate research project (Iniciação Científica).

> This is not a submission for the course — the original assignment required C. This repository is a self-directed reimplementation used purely as a learning exercise for the Java tooling above.

## The problem

Ocean-cleaning drones scan regions of the ocean and report the data as a matrix, where each cell holds the height of garbage accumulated in that square meter. A `0` means open water; any value greater than `0` means garbage. Two cells belong to the same "garbage island" if they're adjacent horizontally or vertically (not diagonally).

The program must, for a given scanned region:

1. **Find every distinct garbage island** in the matrix (a flood-fill / connected-components problem).
2. **Compute the required container depth for each island** — containers have a fixed base of 2m × 3m (6 m²), so the depth needed is the sum of the heights of the island's cells divided by 6, truncated to an integer (rounded up to 1 if the result would be `0 < r < 1`, since an island always needs at least some depth to be shipped).
3. **Find a combination of islands whose depths add up exactly** to a given total container capacity — this is a **subset-sum** problem, solved with dynamic programming.

### Input

The program reads:
1. The container's total depth capacity (integer).
2. The number of rows in the matrix.
3. The number of columns in the matrix.
4. The path to a `.txt` file containing the matrix (values separated by spaces).

### Output

The program prints to standard output:
1. The total number of islands found.
2. The depth of each island, separated by spaces (order doesn't matter).
3. A combination of depths that sums exactly to the container's capacity — or `Nao ha resposta valida!` if no such combination exists.

### Example

Input matrix (`arquivo.txt`):

```
2 3 0 1
1 0 0 2
0 0 12 0
```

Running with a container depth of `4`, `3` rows and `4` columns gives:

```
3
1 1 2
2 1 1
```

(3 islands found, with depths 1, 1 and 2; the combination `1 + 1 + 2 = 4` fills the container exactly.)

## Project structure

```
Exercicio-Programa/
├── pom.xml                          # Maven project file (Java 17, JUnit 5, PITest plugin)
└── src/
    ├── main/
    │   ├── java/com/ep1/
    │   │   ├── EP1.java             # Entry point: argument parsing, orchestrates the whole flow
    │   │   ├── Celula.java          # Represents a single matrix cell (garbage height / island flag)
    │   │   ├── Ilha.java            # Represents a garbage island; builds it via flood-fill and computes its depth
    │   │   ├── Mochila.java         # Subset-sum solver ("Mochila" = knapsack) that fills the container exactly
    │   │   └── LeitorArquivo.java   # Reads the input matrix from a .txt file
    │   └── resources/
    │       ├── arquivosTeste/       # Sample input matrices used in tests
    │       └── saidasEsperadas/     # Expected outputs matching each sample input
    └── test/
        └── java/com/ep1/
            ├── QuantidadeIlhasTest.java     # JUnit tests for island detection/count
            ├── ListaProfundidadesTest.java  # JUnit tests for the depth calculation
            └── ResultadoMochilaTest.java    # JUnit tests for the subset-sum (container-filling) logic
```

## Cloning the project

```bash
git clone https://github.com/filipi-r/Exercicio-Programa.git
cd Exercicio-Programa
```

You can also download it as a ZIP from GitHub (**Code → Download ZIP**) and extract it locally.

## Requirements

- **JDK 17** or later
- **Maven** (3.6+)

## Building

Since this is a Maven project, dependencies (JUnit, PITest) are resolved automatically — no manual setup needed beyond having Maven and a JDK installed.

Compile the project:

```bash
mvn compile
```

Or build a runnable JAR:

```bash
mvn package
```

## Running

After `mvn compile`, you can run the program directly with Maven's `exec` classpath, or via the classes Maven compiled to `target/classes`:

```bash
mvn compile exec:java -Dexec.mainClass="com.ep1.EP1" -Dexec.args="4 3 4 src/main/resources/arquivosTeste/arquivo1.txt"
```

Or, after `mvn package`, running the compiled classes directly:

```bash
java -cp target/classes com.ep1.EP1 4 3 4 src/main/resources/arquivosTeste/arquivo1.txt
```

Arguments, in order: `<container_depth> <rows> <columns> <path_to_input_file>`.

## Running the tests (JUnit)

```bash
mvn test
```

This runs the JUnit 5 test suite covering island detection, depth calculation, and the container-filling (subset-sum) logic, using the sample files under `src/main/resources/`.

## Running mutation testing (PITest)

[PITest](https://pitest.org/) checks how good the test suite actually is by introducing small mutations into the code and verifying whether the tests catch them (a "killed" mutant means the tests caught the change; a "survived" mutant means they didn't).

```bash
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

An HTML mutation coverage report will be generated under `target/pit-reports/`.

## Author

Developed by [filipi-r](https://github.com/filipi-r), based on the original assignment by Lucas Leão Ferreira Barbosa, proposed for the *Introduction to Algorithm Analysis* course at EACH-USP (professor Marcos Lordello Chaim).
