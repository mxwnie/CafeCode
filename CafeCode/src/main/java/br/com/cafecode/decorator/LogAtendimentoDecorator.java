package br.com.cafecode.decorator;

import br.com.cafecode.model.Pedido;

public class LogAtendimentoDecorator implements ServicoDeAtendimento{
    private final ServicoDeAtendimento servicoDeAtendimento;

    public LogAtendimentoDecorator(ServicoDeAtendimento servicoDeAtendimento) {
        this.servicoDeAtendimento = servicoDeAtendimento;
    }

    @Override
    public String registrarPedido(Pedido pedido, double precoFinal) {
        System.out.println("[LOG] iniciando registro do pedido #" + pedido.getNumeroPedido() +
                " para " + pedido.getNomeCliente());

        String resultado = servicoDeAtendimento.registrarPedido(pedido, precoFinal);
        System.out.println("[LOG] Pedido #" + pedido.getNumeroPedido()
                + " registrado com sucesso --- valor: R$" + precoFinal);

        return resultado;
    }
}
