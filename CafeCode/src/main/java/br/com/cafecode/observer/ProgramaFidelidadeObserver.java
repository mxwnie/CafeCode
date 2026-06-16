package br.com.cafecode.observer;

import java.util.HashMap;
import java.util.Map;

public class ProgramaFidelidadeObserver implements  PedidoFinalizadoObserver{
    private final Map<String, Integer> totalPedidosPorCliente = new HashMap<>();

    @Override
    public void aoPedidoFinalizado(PedidoFinalizadoEvento evento) {
        String cliente = evento.getNomeCliente();
        int total = totalPedidosPorCliente.getOrDefault(cliente, 0) + 1;
        totalPedidosPorCliente.put(cliente, total);

        System.out.println("[FIDELIDADE] " + cliente +
                " agora tem " + total + " pedidos finalizados.");

        if(total % 10 == 0){
            System.out.println("[FIDELIDADE] Parabéns " + cliente + "! Voucher de café grátis gerado!");
        }
    }
}
