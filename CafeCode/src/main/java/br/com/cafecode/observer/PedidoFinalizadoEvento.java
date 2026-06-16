package br.com.cafecode.observer;

import br.com.cafecode.model.TamanhoBebida;
import br.com.cafecode.model.Temperatura;

import java.time.LocalDateTime;

public class PedidoFinalizadoEvento {
    private final int numeroPedido;
    private final String nomeCliente;
    private final String nomeBebida;
    private final double precoFinal;
    private final LocalDateTime finalizadoEm;

    public PedidoFinalizadoEvento(int numeroPedido, String nomeCliente, String nomeBebida, double precoFinal, LocalDateTime finalizadoEm) {
        this.numeroPedido = numeroPedido;
        this.nomeCliente = nomeCliente;
        this.nomeBebida = nomeBebida;
        this.precoFinal = precoFinal;
        this.finalizadoEm = LocalDateTime.now();
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getNomeBebida() {
        return nomeBebida;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public LocalDateTime getFinalizadoEm() {
        return finalizadoEm;
    }
}
