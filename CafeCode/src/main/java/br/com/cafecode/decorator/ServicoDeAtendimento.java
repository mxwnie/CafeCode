package br.com.cafecode.decorator;

import br.com.cafecode.model.Pedido;

public interface ServicoDeAtendimento {
    String registrarPedido(Pedido pedido, double precoFinal);
}
