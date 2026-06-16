package br.com.cafecode.observer;

public class RelatorioObserver implements PedidoFinalizadoObserver{
    private int totalPedidosFinalizados = 0;
    private double receitaAcumulada = 0.0;

    @Override
    public void aoPedidoFinalizado(PedidoFinalizadoEvento evento) {
        totalPedidosFinalizados++;
        receitaAcumulada += evento.getPrecoFinal();

        System.out.println("[RELATÓRIO] Total do dia: " + totalPedidosFinalizados +
                " pedidos --- R$" + receitaAcumulada + " acumulado.");
    }
}
