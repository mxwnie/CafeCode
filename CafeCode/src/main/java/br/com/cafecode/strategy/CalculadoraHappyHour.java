package br.com.cafecode.strategy;

import java.time.LocalTime;

public class CalculadoraHappyHour implements CalculadoraDePreco {
    @Override
    public double calcular(double precoBase) {
        LocalTime agora = LocalTime.now();
        LocalTime inicio = LocalTime.of(15, 0);
        LocalTime fim = LocalTime.of(17, 0);

        if(!agora.isBefore(inicio) && !agora.isAfter(fim)){
            return precoBase * 0.70;
        }
        return precoBase;
    }

    @Override
    public String getDescricaoDesconto() {
        return "30% de desconto, válido apenas entre 15h e 17h. Fora desse horário, aplica preço integral.";
    }
}
