package br.com.cafecode;

import br.com.cafecode.adapter.ExibidorDePedido;
import br.com.cafecode.adapter.PainelCozinhaAdapter;
import br.com.cafecode.decorator.AtendimentoService;
import br.com.cafecode.decorator.BonusFidelidadeDecorator;
import br.com.cafecode.decorator.LogAtendimentoDecorator;
import br.com.cafecode.decorator.ServicoDeAtendimento;
import br.com.cafecode.factory.Bebida;
import br.com.cafecode.factory.BebidaFactory;
import br.com.cafecode.factory.TipoBebida;
import br.com.cafecode.model.Pedido;
import br.com.cafecode.model.TamanhoBebida;
import br.com.cafecode.model.Temperatura;
import br.com.cafecode.observer.*;
import br.com.cafecode.strategy.CalculadoraDePreco;
import br.com.cafecode.strategy.PerfilCliente;
import br.com.cafecode.strategy.PrecoStrategyFactory;

import java.sql.SQLOutput;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args){
        try{
            Pedido pedidoCompleto = new Pedido.Builder()
                    .numeroPedido(1)
                    .nomeCliente("Sabrina")
                    .nomeBebida("Cappuccino")
                    .tamanho(TamanhoBebida.GRANDE)
                    .temperatura(Temperatura.QUENTE)
                    .adicionaisExtras("Chocolate")
                    .adicionaisExtras("Canela")
                    .observacao("Leite zero lactose")
                    .retiradaNoLocal(false)
                    .build();

            Pedido pedidoObrigatorio = new Pedido.Builder()
                    .numeroPedido(2)
                    .nomeCliente("Carlos")
                    .nomeBebida("Espresso")
                    .tamanho(TamanhoBebida.PEQUENO)
                    .build();

            System.out.println(pedidoCompleto);
            System.out.println(pedidoObrigatorio);
        } catch (Exception erro){
            System.out.println("Erro ao criar pedido: " + erro.getMessage());
        }

        try{
            Bebida bebida1 = BebidaFactory.criar(TipoBebida.ESPRESSO);
            Bebida bebida2 = BebidaFactory.criar(TipoBebida.CAPPUCCINO);
            Bebida bebida3 = BebidaFactory.criar(TipoBebida.CHOCOLATE_QUENTE);
            System.out.println("Bebida: " + bebida1.getNome());
            System.out.println("Preco base: R$" + bebida1.getPrecoBase());
            System.out.println();
            System.out.println("Bebida: " + bebida2.getNome());
            System.out.println("Preco base: R$" + bebida2.getPrecoBase());
            System.out.println();
            System.out.println("Bebida: " + bebida3.getNome());
            System.out.println("Preco base: R$" + bebida3.getPrecoBase());
            System.out.println();
        } catch (Exception erro){
            System.out.println("Erro ao criar bebida: " + erro.getMessage());
        }

        try{
            Bebida bebida = BebidaFactory.criar(TipoBebida.CAPPUCCINO);
            double precoBase = bebida.getPrecoBase();

            double precoGrande = precoBase * TamanhoBebida.GRANDE.getFator();

            PerfilCliente[] perfis = {
                    PerfilCliente.CLIENTE_COMUM,
                    PerfilCliente.CLIENTE_FIDELIDADE,
                    PerfilCliente.CLIENTE_ESTUDANTE
            };

            System.out.println("Bebida: " + bebida.getNome());
            System.out.println("Tamanho: " + TamanhoBebida.GRANDE);
            System.out.println();

            for(PerfilCliente perfil : perfis){
                CalculadoraDePreco calculadora = PrecoStrategyFactory.criar(perfil);
                double precoFinal = calculadora.calcular(precoGrande);

                System.out.println("Perfil: " + perfil);
                System.out.println("Valor final: " + precoFinal);
                System.out.println("Desconto aplicado: " + calculadora.getDescricaoDesconto());
            }
        } catch (Exception erro){
            System.out.println("Erro: " + erro.getMessage());
        }

        try{
            Pedido pedido = new Pedido.Builder()
                    .numeroPedido(3)
                    .nomeCliente("Julia")
                    .nomeBebida("Latte")
                    .tamanho(TamanhoBebida.GRANDE)
                    .temperatura(Temperatura.QUENTE)
                    .build();

            ExibidorDePedido exibidor = new PainelCozinhaAdapter();

            exibidor.exibirNovoPedido(pedido);
            exibidor.marcarPedidoPronto(pedido.getNumeroPedido());
        } catch (Exception erro){
            System.out.println("Erro: " + erro.getMessage());
        }

        try{
            Pedido pedidoClienteFidelidade = new Pedido.Builder()
                    .numeroPedido(4)
                    .nomeCliente("Francisco")
                    .nomeBebida("Chocolate quente")
                    .tamanho(TamanhoBebida.MEDIO)
                    .build();
            Pedido pedidoClienteComum = new Pedido.Builder()
                    .numeroPedido(5)
                    .nomeCliente("Lucas")
                    .nomeBebida("Cappuccino")
                    .tamanho(TamanhoBebida.MEDIO)
                    .build();

            Bebida bebidaFidelidade = BebidaFactory.criar(TipoBebida.CHOCOLATE_QUENTE);
            Bebida bebidaComum = BebidaFactory.criar(TipoBebida.CAPPUCCINO);

            double valorFidelidade = bebidaFidelidade.getPrecoBase() * TamanhoBebida.MEDIO.getFator();
            double valorComum = bebidaComum.getPrecoBase() * TamanhoBebida.MEDIO.getFator();

            ServicoDeAtendimento atendimento = new LogAtendimentoDecorator(
                    new BonusFidelidadeDecorator(
                            new AtendimentoService()
                    )
            );

            System.out.println("--- cliente fidelidade ---");
            System.out.println(atendimento.registrarPedido(
                    pedidoClienteFidelidade,
                    valorFidelidade
            ));

            System.out.println();

            System.out.println("--- cliente comum ---");
            System.out.println(atendimento.registrarPedido(
                    pedidoClienteComum,
                    valorComum
            ));

            System.out.println();

        } catch (Exception erro){
            System.out.println("Erro: " + erro.getMessage());
        }

        try{
            PedidoEventPublisher publisher = new PedidoEventPublisher();
            publisher.registrar(new CozinhaObserver());
            publisher.registrar(new ProgramaFidelidadeObserver());
            publisher.registrar(new RelatorioObserver());

            String cliente = "Francisco";

            System.out.println("--- 3 pedidos do mesmo cliente ---");
            for(int i = 1; i <= 3; i++){
                PedidoFinalizadoEvento evento = new PedidoFinalizadoEvento(
                        100 + i,
                        cliente,
                        "Cappuccino",
                        12.50,
                        LocalDateTime.now()
                );

                publisher.publicarPedidoFinalizado(evento);
                System.out.println();
            }
            System.out.println("--- 10 pedidos consecutivos do mesmo cliente ---");
            for(int i = 1; i <= 10; i++){
                PedidoFinalizadoEvento evento = new PedidoFinalizadoEvento(
                        200 + i,
                        cliente,
                        "Espresso",
                        8.00,
                        LocalDateTime.now()
                );

                publisher.publicarPedidoFinalizado(evento);
                System.out.println();
            }
        } catch(Exception erro){
            System.out.println("Erro: " + erro.getMessage());
        }
    }
}