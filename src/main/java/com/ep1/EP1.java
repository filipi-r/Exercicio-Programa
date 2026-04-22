package com.ep1;

import java.util.ArrayList;
import java.util.List;

public class EP1 {
    public static void main(String[] args) {
        int linhas = 0, colunas = 0;
        Mochila container;
        Celula[][] matriz_mar;
        List<Ilha> ilhas = new ArrayList<>();
        int[] profundidades;
        
        try{ 
            VerificaEntradaValida(args);
        } catch(ArrayIndexOutOfBoundsException | NumberFormatException e) {
            System.out.println(e);
            System.exit(0);
        }
        
        linhas = Integer.parseInt(args[1]);
        colunas = Integer.parseInt(args[2]);
        container = new Mochila(Integer.parseInt(args[0]));

        matriz_mar = new Celula[linhas][colunas];

        for (int i = 0; i < matriz_mar.length; i++) {
            for (int j = 0; j < matriz_mar[i].length; j++) {
                matriz_mar[i][j] = new Celula();
            }
        }

        LeitorArquivo.lerArquivo(matriz_mar, args[3]);

        for (int i = 0; i < matriz_mar.length; i++) {
            for (int j = 0; j < matriz_mar[i].length; j++) {
                Celula celula = matriz_mar[i][j];
                if(celula.getPertenceIlha() || celula.getAlturaLixo() <= 0) continue;
                
                Ilha nova_ilha = new Ilha();
                nova_ilha.montarIlha(matriz_mar, i, j);
                ilhas.add(nova_ilha);
            }
        }

        int qtd_ilhas = getQuantidadeIlhas(ilhas);
        profundidades = new int[qtd_ilhas];

        for (int i = 0; i < qtd_ilhas; i++) {
            Ilha ilha = ilhas.get(i);
            ilha.calcularProfundidadeTotal();
            profundidades[i] = ilha.getProfundidadeTotal();
        }

        container.setValores(profundidades);
        container.encheMochila();
        imprimeSaida(qtd_ilhas, profundidades, container);
    }

    static void imprimeSaida(int qtd_ilhas, int[] profundidades, Mochila container) {
        System.out.println(qtd_ilhas);

        for (int profundidade : profundidades) {
            System.out.print(profundidade + " ");
        }

        container.imprimeResultados();
    }


    static void VerificaEntradaValida(String[] args) {
        if(args.length < 4) {
            throw new ArrayIndexOutOfBoundsException("Entrada Invalida");
        }

        if(!isNumero(args[0])) {
            throw new NumberFormatException("Entrada Invalida");
        }

        if(!isNumero(args[1])) {
            throw new NumberFormatException("Entrada Invalida");
        }

        if(!isNumero(args[2])) { 
            throw new NumberFormatException("Entrada Invalida");
        }
    }

    static int getQuantidadeIlhas(List<Ilha> ilhas)  {
        return ilhas.size();
    } 

    static boolean isNumero(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt((i));
            if(c < '0' || c > '9') {
                return false;
            }

        }
        return true;
    }

    void inicializaMatrizMar(Celula[][] matriz_mar) {
        
    }

    
}
