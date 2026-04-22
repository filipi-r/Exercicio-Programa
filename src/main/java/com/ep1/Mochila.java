package com.ep1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Mochila {
    private int tamanho;
    private int[] valores;
    private boolean[][] matriz_resultado;
    private List<Integer> resultados = new ArrayList<>();

    Mochila(int tamanho) {
        this.tamanho = tamanho;
    }

    public void encheMochila() {
        if(valores == null) {
            System.out.println("Valores inválidos");
            return;
        }

        matriz_resultado = new boolean[valores.length+1][tamanho+1];
        matriz_resultado[0][0] = true;
        for (boolean bs : matriz_resultado[0]) {
            bs = false;
        }

        for(int i = 1; i < matriz_resultado.length; i++) {
            for(int j = 0; j < matriz_resultado[i].length; j++) {
                matriz_resultado[i][j] = false;

                if(matriz_resultado[i-1][j] == true) {
                    matriz_resultado[i][j] = true;
                }
                if(j-valores[i-1] >= 0) {
                    if(matriz_resultado[i-1][j-valores[i-1]]) {
                        matriz_resultado[i][j] = true;
                    }
                }
            }
        }
        preencheResultados(matriz_resultado[0].length-1);
    }
    
    public void preencheResultados(int j) {
        if(j == 0) {
            return;
        }
        for(int i = 1; i < matriz_resultado.length; i++) {
            if(!matriz_resultado[i][j]) continue;
            resultados.add(valores[i-1]);
            j -= valores[i-1];
            preencheResultados(j);
            break;
        }
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    public int[] getValores() {
        return this.valores;
    }

    public void setValores(int[] valores) {
        Arrays.sort(valores);
        this.valores = valores;
    }

    public void imprimeResultados() {
        System.out.println();
        if(resultados.size() == 0) {
            System.out.println("Nao ha resposta valida!");
            return;
        }
        for (Integer i : resultados) {
            System.out.print(i + " ");
        }
    }
}
