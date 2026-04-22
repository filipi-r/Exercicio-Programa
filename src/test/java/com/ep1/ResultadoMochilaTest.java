package com.ep1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ResultadoMochilaTest {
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
    void resultadoMochilaTest1() {
        int tamanhoMochila = 4;
        EP1.main(new String[]{"4", "3", "4", "src/main/resources/arquivosTeste/arquivo1.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado1.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);

        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }

    @Test
    void resultadoMochilaTest2() {
        EP1.main(new String[]{"10", "3", "3", "src/main/resources/arquivosTeste/arquivo2.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String resultadoMochilaRecebido = saidasString[2];
        String resultadoMochilaEsperado = "Nao ha resposta valida!";

        assertEquals(resultadoMochilaEsperado, resultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }

    @Test
    void resultadoMochilaTest3() {
        int tamanhoMochila = 25;
        EP1.main(new String[]{"25", "8", "8", "src/main/resources/arquivosTeste/arquivo3.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado3.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);

        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }

    @Test
    void resultadoMochilaTest4() {
        int tamanhoMochila = 17;
        EP1.main(new String[]{"17", "6", "7", "src/main/resources/arquivosTeste/arquivo4.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado4.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);

        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }
    @Test
    void resultadoMochilaTest5() {
        int tamanhoMochila = 26;
        EP1.main(new String[]{"26", "8", "8", "src/main/resources/arquivosTeste/arquivo5.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado5.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);

        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }
    @Test
    void resultadoMochilaTest6() {
        int tamanhoMochila = 52;
        EP1.main(new String[]{"52", "32", "32", "src/main/resources/arquivosTeste/arquivo6.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado6.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);
        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }
    @Test
    void resultadoMochilaTest7() {
        int tamanhoMochila = 1024;
        EP1.main(new String[]{"1024", "32", "32", "src/main/resources/arquivosTeste/arquivo7.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado7.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);
        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }
    @Test
    void resultadoMochilaTest8() {
        int tamanhoMochila = 100;
        EP1.main(new String[]{"100", "128", "128", "src/main/resources/arquivosTeste/arquivo8.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado8.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);
        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }
    /*@Test
    void resultadoMochilaTest9() {
        int tamanhoMochila = 12;
        EP1.main(new String[]{"12", "128", "128", "src/main/resources/arquivosTeste/arquivo9.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado9.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);
        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }*/
    @Test
    void resultadoMochilaTest10() {
        int tamanhoMochila = 300;
        EP1.main(new String[]{"300", "256", "256", "src/main/resources/arquivosTeste/arquivo10.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] resultadoMochilaRecebidoString = saidasString[2].split((" "));
        int[] resultadoMochilaRecebido = new int[resultadoMochilaRecebidoString.length];
        
        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado10.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        List<String> listaProfundidadesEsperadasString = new ArrayList<>(Arrays.asList(saidasEsperadasString[1].split(" ")));
        for (int i = 0; i < resultadoMochilaRecebido.length; i++) {
            assertTrue(listaProfundidadesEsperadasString.remove(resultadoMochilaRecebidoString[i]), "Resultado Mochila Incorreto!");
            resultadoMochilaRecebido[i] = Integer.parseInt(resultadoMochilaRecebidoString[i]);
        }

        int somaResultadoMochilaRecebido = 0;
        for (int i : resultadoMochilaRecebido) {
            somaResultadoMochilaRecebido+=i;
        }

        assertEquals(tamanhoMochila, somaResultadoMochilaRecebido, "Resultado Mochila Incorreto!");
    }
}
