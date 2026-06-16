package br.com.cafecode.strategy;

import java.time.LocalTime;

public interface CalculadoraDePreco {
    double calcular(double precoBase);
    String getDescricaoDesconto();
}
