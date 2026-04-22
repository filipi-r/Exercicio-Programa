package com.ep1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeitorArquivo {
    public static void lerArquivo(Celula[][] matriz_mar, String nomeArquivoString) {
        try {
            File arquivo = new File(nomeArquivoString);
            Scanner leitor = new Scanner (arquivo);

            for (Celula[] linha : matriz_mar) {
                for (Celula celula : linha) {
                    if(!leitor.hasNextInt()) break;

                    int altura_lixo = leitor.nextInt();
                    celula.setAlturaLixo(altura_lixo);
                }
            }

            leitor.close();
        } catch (FileNotFoundException e) {
            System.err.println(e);
        }
    }
}
