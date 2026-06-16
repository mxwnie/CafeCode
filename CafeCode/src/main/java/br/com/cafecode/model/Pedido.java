package br.com.cafecode.model;

import java.util.ArrayList;
import java.util.List;

public final class Pedido {
    private final int numeroPedido;
    private final String nomeCliente;
    private final String nomeBebida;
    private final TamanhoBebida tamanho;
    private final Temperatura temperatura;
    private final List<String> adicionaisExtras;
    private final String observacao;
    private final boolean retiradaNoLocal;

    private Pedido(Builder builder){
        this.numeroPedido = builder.numeroPedido;
        this.nomeCliente = builder.nomeCliente;
        this.nomeBebida = builder.nomeBebida;
        this.tamanho = builder.tamanho;
        this.temperatura = builder.temperatura;
        this.adicionaisExtras = List.copyOf(builder.adicionaisExtras);
        this.observacao = builder.observacao;
        this.retiradaNoLocal =builder.retiradaNoLocal;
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

    public TamanhoBebida getTamanho() {
        return tamanho;
    }

    public Temperatura getTemperatura() {
        return temperatura;
    }

    public List<String> getAdicionaisExtras() {
        return List.copyOf(adicionaisExtras);
    }

    public String getObservacao() {
        return observacao;
    }

    public boolean isRetiradaNoLocal() {
        return retiradaNoLocal;
    }

    @Override
    public String toString(){
        return "Pedido{" +
                "numeroPedido=" + numeroPedido +
                ", nomeCliente='" + nomeCliente + '\'' +
                ", nomeBebida='" + nomeBebida + '\'' +
                ", tamanho='" + tamanho + '\'' +
                ", temperatura='" + temperatura + '\'' +
                ", adicionaisExtras='" + adicionaisExtras +
                ", observacao='" + observacao + '\'' +
                ", retiradaNoLocal='" + retiradaNoLocal +
                '}';
    }

    public static class Builder{
        private int numeroPedido;
        private String nomeCliente;
        private String nomeBebida;
        private TamanhoBebida tamanho;
        private Temperatura temperatura = Temperatura.QUENTE;
        private List<String> adicionaisExtras = new ArrayList<>();
        private String observacao = "";
        private boolean retiradaNoLocal = true;

        public Builder numeroPedido(int numeroPedido){
            this.numeroPedido = numeroPedido;
            return this;
        }

        public Builder nomeCliente(String nomeCliente){
            this.nomeCliente = nomeCliente;
            return this;
        }

        public Builder nomeBebida(String nomeBebida){
            this.nomeBebida = nomeBebida;
            return this;
        }

        public Builder tamanho(TamanhoBebida tamanho){
            this.tamanho = tamanho;
            return this;
        }

        public Builder temperatura(Temperatura temperatura){
            this.temperatura = temperatura;
            return this;
        }

        public Builder adicionaisExtras(String adicionaisExtras){
            this.adicionaisExtras.add(adicionaisExtras);
            return this;
        }

        public Builder observacao(String observacao){
            this.observacao = observacao;
            return this;
        }

        public Builder retiradaNoLocal(boolean retiradaNoLocal){
            this.retiradaNoLocal = retiradaNoLocal;
            return this;
        }

        public Pedido build() throws Exception{
            if(nomeCliente == null || nomeCliente.isBlank()){
                throw new Exception("Nome do cliente é obrigatório");
            }
            if(nomeBebida == null || nomeBebida.isBlank()){
                throw new Exception("Nome da bebida é obrigatório");
            }
            if(numeroPedido <= 0){
                throw new Exception("Número do pedido deve ser maior que zero");
            }

            return new Pedido(this);
        }
    }
}
