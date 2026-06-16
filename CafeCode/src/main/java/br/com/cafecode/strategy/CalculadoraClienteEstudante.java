package br.com.cafecode.strategy;

import java.time.LocalTime;

public class CalculadoraClienteEstudante implements CalculadoraDePreco {
    @Override
    public double calcular(double precoBase) {
        LocalTime agora = LocalTime.now();
        LocalTime inicio = LocalTime.of(7, 0);
        LocalTime fim = LocalTime.of(12, 0);

        if(!agora.isBefore(inicio) && !agora.isAfter(fim)){
            return precoBase * 0.85;
        }
        return precoBase;
    }

    @Override
    public String getDescricaoDesconto() {
        return "15% de desconto, válido apenas entre 07h e 12h. Fora desse horário, nenhum desconto.";
    }
}
