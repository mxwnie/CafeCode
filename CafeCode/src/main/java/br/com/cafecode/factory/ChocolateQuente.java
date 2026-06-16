package br.com.cafecode.factory;

public class ChocolateQuente implements Bebida {
    public String getNome(){
        return "Chocolate Quente";
    }

    public String getDescricao(){
        return "Bebida doce, feita à base de chocolate misturado com leite quente.";
    }

    public double getPrecoBase(){
        return 25.00;
    }
}
