package br.com.cafecode.strategy;

import java.time.LocalTime;

public class CalculadoraFuncionario implements CalculadoraDePreco {
    @Override
    public double calcular(double precoBase) {
        return precoBase * 0.75;
    }

    @Override
    public String getDescricaoDesconto() {
        return "25% de desconto sobre o preço base.";
    }
}
