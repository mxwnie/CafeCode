package br.com.cafecode.adapter;

public class PainelCozinhaFornecedor {
    public void novoItemNaFila(String codigoPedido, String descricaoItem, String clienteDestino){
        System.out.println("[PAINEL FÍSICO] NOVO: #" + codigoPedido
            + " | " + descricaoItem + " | Para: " + clienteDestino);
    }
    public void atualizarStatusItem(String codigoPedido, String novoStatus){
        System.out.println("[PAINEL FÍSICO] UPDATE: #" + codigoPedido + " -> " + novoStatus);
    }
}
