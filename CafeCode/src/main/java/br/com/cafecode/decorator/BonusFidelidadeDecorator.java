package br.com.cafecode.decorator;

import br.com.cafecode.model.Pedido;
import br.com.cafecode.strategy.PerfilCliente;

public class BonusFidelidadeDecorator implements ServicoDeAtendimento{
    private final ServicoDeAtendimento servicoDeAtendimento;
    private PerfilCliente perfilCliente = null;

    public BonusFidelidadeDecorator(ServicoDeAtendimento servicoDeAtendimento) {
        this.servicoDeAtendimento = servicoDeAtendimento;
        this.perfilCliente = perfilCliente;
    }

    @Override
    public String registrarPedido(Pedido pedido, double precoFinal) {
        String resultado = servicoDeAtendimento.registrarPedido(pedido, precoFinal);

        if(perfilCliente == PerfilCliente.CLIENTE_FIDELIDADE){
            System.out.println("[FIDELIDADE] +1 ponto creditado para " + pedido.getNomeCliente());
        }
        return resultado;
    }
}
