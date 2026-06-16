package br.com.cafecode.observer;

import br.com.cafecode.model.Pedido;
import br.com.cafecode.strategy.CalculadoraDePreco;
import br.com.cafecode.strategy.PerfilCliente;
import br.com.cafecode.strategy.PrecoStrategyFactory;

import java.time.LocalDateTime;

public class AtendimentoFacade {
    private final PedidoEventPublisher pedidoEventPublisher;

    public AtendimentoFacade(PedidoEventPublisher pedidoEventPublisher) {
        this.pedidoEventPublisher = pedidoEventPublisher;
    }

    public void finalizarPedido(Pedido pedido, double precoFinal){
        PerfilCliente perfil = null;
        CalculadoraDePreco calculadora = PrecoStrategyFactory.criar(perfil);
        LocalDateTime agora = LocalDateTime.now();

        PedidoFinalizadoEvento evento = new PedidoFinalizadoEvento(
                pedido.getNumeroPedido(),
                pedido.getNomeCliente(),
                pedido.getNomeBebida(),
                precoFinal,
                agora
        );
        pedidoEventPublisher.publicarPedidoFinalizado(evento);
    }
}
