package com.ep1;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ListaProfundidadesTest {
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
    void getListaProfundidadesTeste1() {
        EP1.main(new String[]{"4", "3", "4", "src/main/resources/arquivosTeste/arquivo1.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado1.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste2() {
        EP1.main(new String[]{"10", "3", "3", "src/main/resources/arquivosTeste/arquivo2.txt"});
        
        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado2.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste3() {
        EP1.main(new String[]{"25", "8", "8", "src/main/resources/arquivosTeste/arquivo3.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado3.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste4() {
        EP1.main(new String[]{"17", "6", "7", "src/main/resources/arquivosTeste/arquivo4.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado4.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste5() {
        EP1.main(new String[]{"26", "8", "8", "src/main/resources/arquivosTeste/arquivo5.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado5.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste6() {
        EP1.main(new String[]{"52", "32", "32", "src/main/resources/arquivosTeste/arquivo6.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado6.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste7() {
        EP1.main(new String[]{"1024", "32", "32", "src/main/resources/arquivosTeste/arquivo7.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado7.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    @Test
    void getListaProfundidadesTeste8() {
        EP1.main(new String[]{"100", "128", "128", "src/main/resources/arquivosTeste/arquivo8.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado8.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
    /*@Test
    void getListaProfundidadesTeste9() {
        EP1.main(new String[]{"12", "128", "128", "src/main/resources/arquivosTeste/arquivo9.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado9.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }*/
    @Test
    void getListaProfundidadesTeste10() {
        EP1.main(new String[]{"300", "256", "256", "src/main/resources/arquivosTeste/arquivo10.txt"});

        String[] saidasString = saida.toString().split("\\R");
        String[] listaProfundidadesRecebidasString = saidasString[1].split((" "));
        int[] listaProfundidadesRecebidas = new int[listaProfundidadesRecebidasString.length];

        for (int i = 0; i < listaProfundidadesRecebidas.length; i++) {
            listaProfundidadesRecebidas[i] = Integer.parseInt(listaProfundidadesRecebidasString[i]);
        }

        String[] saidasEsperadasString = null;

        try {
            Path arquivo = Path.of("src/main/resources/saidasEsperadas/resultado10.txt");
            saidasEsperadasString = Files.readString(arquivo).split("\\R");
        } catch (IOException e) {
            fail("Arquivo inexistente");
        }

        String[] listaProfundidadesEsperadasString = saidasEsperadasString[1].split(" ");
        int[] listaProfundidadesEsperadas = new int[listaProfundidadesEsperadasString.length];
        for (int i = 0; i < listaProfundidadesEsperadas.length; i++) {
            listaProfundidadesEsperadas[i] = Integer.parseInt(listaProfundidadesEsperadasString[i]);
        }
        
        Arrays.sort(listaProfundidadesRecebidas);
        Arrays.sort(listaProfundidadesEsperadas);

        assertArrayEquals(listaProfundidadesEsperadas, listaProfundidadesRecebidas, "Lista de profundidades incorreta!");

    }
}
