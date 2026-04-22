package com.ep1;

public class Celula {
    private int altura_lixo;
    private boolean pertence_ilha = false;

    public int getAlturaLixo() {
      return this.altura_lixo;
    }
    public void setAlturaLixo(int value) {
      this.altura_lixo = value;
    }

    public boolean getPertenceIlha() {
      return this.pertence_ilha;
    }
    public void setPertenceIlha(boolean value) {
      this.pertence_ilha = value;
    }
}
