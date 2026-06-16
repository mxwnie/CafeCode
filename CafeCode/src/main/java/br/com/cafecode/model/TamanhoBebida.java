package br.com.cafecode.model;

public enum TamanhoBebida {
    PEQUENO(1.0),
    MEDIO(1.3),
    GRANDE(1.6);

    private final double fator;

    TamanhoBebida(double fator){
        this.fator = fator;
    }

    public double getFator(){
        return fator;
    }
}
