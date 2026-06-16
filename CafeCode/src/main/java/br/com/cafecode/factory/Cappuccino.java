package br.com.cafecode.factory;

public class Cappuccino implements Bebida {
    public String getNome(){
        return "Cappuccino";
    }

    public String getDescricao(){
        return "bebida italiana à base de café, composta por uma dose de café espresso, leite vaporizado e uma camada densa de espuma de leite.";
    }

    public double getPrecoBase(){
        return 16.00;
    }
}
