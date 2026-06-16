package br.com.cafecode.strategy;

public class CalculadoraClienteFidelidade implements CalculadoraDePreco {
    @Override
    public double calcular(double precoBase) {
        return precoBase *0.90;
    }

    @Override
    public String getDescricaoDesconto() {
        return "10% de desconto sobre o preço base.";
    }

}
