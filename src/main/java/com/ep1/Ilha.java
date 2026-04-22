package com.ep1;

import java.util.ArrayList;
import java.util.List;

public class Ilha {
    List<Celula> celulas = new ArrayList<>();
    private int profundidadeTotal;

    public int getProfundidadeTotal() {
        return this.profundidadeTotal;
    }

    public void imprimeProfundidadeTotal() {
        System.out.println(this.profundidadeTotal);
    }

    public void calcularProfundidadeTotal() {
        int soma = 0;
        for (Celula celula : celulas) {
            soma += celula.getAlturaLixo();
        }

        this.profundidadeTotal = soma/6;

        if(profundidadeTotal == 0) profundidadeTotal = 1;
    }

    public void montarIlha(Celula[][] matriz_mar, int i, int j) {
        Celula celula = matriz_mar[i][j];

        if(celula.getPertenceIlha() || celula.getAlturaLixo() <= 0) {
            return;
        }

        celula.setPertenceIlha(true);
        celulas.add(celula);

        if(i+1 < matriz_mar.length) montarIlha(matriz_mar, i+1, j);
        if(i > 0) montarIlha(matriz_mar, i-1, j);
        if(j+1 < matriz_mar[i].length) montarIlha(matriz_mar, i, j+1);
        if(j > 0) montarIlha(matriz_mar, i, j-1);
    }

    public void imprime() {
        System.out.print("valor das celulas: " );
        for (Celula celula : celulas) {
            System.out.print(celula.getAlturaLixo() + " ");
        }
        System.out.println();
        System.out.println("Profundidade Total: " + profundidadeTotal);
    }
}
