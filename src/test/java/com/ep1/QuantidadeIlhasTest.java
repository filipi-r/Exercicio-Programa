package com.ep1;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
/*import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;*/

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class QuantidadeIlhasTest {
    private final ByteArrayOutputStream saida = new ByteArrayOutputStream();
    private final PrintStream consoleOriginal = System.out;

    @BeforeEach
    void configurarSaidaConsole() {
        System.setOut(new PrintStream(saida));
    }

    @AfterEach
    void restaurarConsole() {
        System.setOut(consoleOriginal);
    }

    @Test
    void getQuantidadeIlhasTeste1() {
        EP1.main(new String[]{"4", "3", "4", "src/main/resources/arquivosTeste/arquivo1.txt"});

        String[] saidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasString[0]);
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado1.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste2() {
        EP1.main(new String[]{"10", "3", "3", "src/main/resources/arquivosTeste/arquivo2.txt"});

        String[] saidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasString[0]);
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado2.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Numero de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste3() {
        EP1.main(new String[]{"25", "8", "8", "src/main/resources/arquivosTeste/arquivo3.txt"});

        String[] saidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasString[0]);
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado3.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste4() {
        EP1.main(new String[]{"17", "6", "7", "src/main/resources/arquivosTeste/arquivo4.txt"});

        String[] saidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasString[0]);
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado4.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste5() {
        EP1.main(new String[]{"26", "8", "8", "src/main/resources/arquivosTeste/arquivo5.txt"});

        String[] saidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasString[0]);
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado5.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste6() {
        EP1.main(new String[]{"52", "32", "32", "src/main/resources/arquivosTeste/arquivo6.txt"});

        String[] saidasRecebidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasRecebidasString[0]);

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado6.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste7() {
        EP1.main(new String[]{"1024", "32", "32", "src/main/resources/arquivosTeste/arquivo7.txt"});

        String[] saidasRecebidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasRecebidasString[0]);

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado7.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    @Test
    void getQuantidadeIlhasTeste8() {
        EP1.main(new String[]{"100", "128", "128", "src/main/resources/arquivosTeste/arquivo8.txt"});

        String[] saidasRecebidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasRecebidasString[0]);

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado8.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
    /*@Test
    void getQuantidadeIlhasTeste9() {
        EP1.main(new String[]{"12", "128", "128", "src/main/resources/arquivosTeste/arquivo9.txt"});

        String[] saidasRecebidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasRecebidasString[0]);

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado9.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }*/
    @Test
    void getQuantidadeIlhasTeste10() {
        EP1.main(new String[]{"300", "256", "256", "src/main/resources/arquivosTeste/arquivo10.txt"});

        String[] saidasRecebidasString = saida.toString().split("\\R");
        int qtdIlhasRecebido = Integer.parseInt(saidasRecebidasString[0]);

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado10.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }
        int qtdIlhasEsperado = Integer.parseInt(saidasEsperadasString[0]);

        assertEquals(qtdIlhasEsperado, qtdIlhasRecebido, "Número de Ilhas Incorreto!");

    }
}
