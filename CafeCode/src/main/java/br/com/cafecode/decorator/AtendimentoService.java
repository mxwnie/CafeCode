package br.com.cafecode.decorator;

import br.com.cafecode.model.Pedido;

public class AtendimentoService implements ServicoDeAtendimento{

    @Override
    public String registrarPedido(Pedido pedido, double precoFinal) {
        return "Pedido #" + pedido.getNumeroPedido() + " registrado --- R$" + precoFinal;
    }
}
