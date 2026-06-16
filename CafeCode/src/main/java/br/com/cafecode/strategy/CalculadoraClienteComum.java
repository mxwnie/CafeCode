package br.com.cafecode.strategy;

import java.time.LocalTime;

public class CalculadoraClienteComum implements CalculadoraDePreco {
    @Override
    public double calcular(double precoBase){
        return precoBase;
    }

    @Override
    public String getDescricaoDesconto() {
        return "Sem desconto, preço base integral.";
    }
}
