package br.com.cafecode.factory;

public class Latte implements Bebida {
    public String getNome(){
        return "Latte";
    }

    public String getDescricao(){
        return "Bebida clássica feita com uma dose de café espresso e duas doses de leite vaporizado, finalizada com uma fina camada de espuma.";
    }

    public double getPrecoBase(){
        return 14.00;
    }
}
