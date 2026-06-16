package br.com.cafecode.factory;

public class Espresso implements Bebida {
    public String getNome(){
        return "Espresso";
    }

    public String getDescricao(){
        return "bebida concentrada e encorpada, extraída usando água quente sob alta pressão através de café moído.";
    }

    public double getPrecoBase(){
        return 12.00;
    }
}
