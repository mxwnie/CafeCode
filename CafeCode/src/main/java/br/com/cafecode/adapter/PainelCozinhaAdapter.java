package br.com.cafecode.adapter;

import br.com.cafecode.model.Pedido;

public class PainelCozinhaAdapter implements ExibidorDePedido{
    private final PainelCozinhaFornecedor fornecedor;

    public PainelCozinhaAdapter(){
        this.fornecedor = new PainelCozinhaFornecedor();
    }

    public PainelCozinhaAdapter(PainelCozinhaFornecedor fornecedor){
        this.fornecedor = fornecedor;
    }

    @Override
    public void exibirNovoPedido(Pedido pedido) {
        String codigoPedido = String.valueOf(pedido.getNumeroPedido());
        String descricaoItem = pedido.getNomeBebida() + " - " + pedido.getTamanho();
        String clienteDestino = pedido.getNomeCliente();

        fornecedor.novoItemNaFila(
                codigoPedido,
                descricaoItem,
                clienteDestino
        );
    }

    @Override
    public void marcarPedidoPronto(int numeroPedido) {
        String codigoPedido = String.valueOf(numeroPedido);
        fornecedor.atualizarStatusItem(codigoPedido, "PRONTO PARA RETIRADA");
    }
}
