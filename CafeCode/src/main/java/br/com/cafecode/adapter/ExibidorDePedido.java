package br.com.cafecode.adapter;

import br.com.cafecode.model.Pedido;

public interface ExibidorDePedido {
    void exibirNovoPedido(Pedido pedido);
    void marcarPedidoPronto(int numeroPedido);
}
