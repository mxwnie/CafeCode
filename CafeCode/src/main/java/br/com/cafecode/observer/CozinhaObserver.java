package br.com.cafecode.observer;

public class CozinhaObserver implements PedidoFinalizadoObserver{

    public void aoPedidoFinalizado(PedidoFinalizadoEvento evento) {
        System.out.println("[COZINHA] Pedido #" + evento.getNumeroPedido() +
                " de " + evento.getNomeCliente() + " retirado da fila de pendentes.");
    }
}
