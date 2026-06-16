package br.com.cafecode.strategy;

import br.com.cafecode.factory.Bebida;
import br.com.cafecode.model.TamanhoBebida;

public class CalculadoraDePedido {
    public double CalcularPrecoFinal(
            Bebida bebida,
            TamanhoBebida tamanho,
            CalculadoraDePreco estrategia
    ){
        double precoAjustado = bebida.getPrecoBase() * tamanho.getFator();
        return estrategia.calcular(precoAjustado);
    }
}
