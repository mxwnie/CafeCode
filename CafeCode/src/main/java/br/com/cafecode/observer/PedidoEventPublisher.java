package br.com.cafecode.observer;

import java.util.ArrayList;
import java.util.List;

public class PedidoEventPublisher {
    private final List<PedidoFinalizadoObserver> observers = new ArrayList<>() {
    };

    public void registrar(PedidoFinalizadoObserver observer){
        observers.add(observer);
    }

    public void publicarPedidoFinalizado(PedidoFinalizadoEvento evento){
        for(PedidoFinalizadoObserver observer : observers){
            try{
                observer.aoPedidoFinalizado(evento);
            } catch(Exception erro){
                System.out.println("[ERRO OBSERVER] Falha ao notificar: " + erro.getMessage());
            }
        }
    }
}
