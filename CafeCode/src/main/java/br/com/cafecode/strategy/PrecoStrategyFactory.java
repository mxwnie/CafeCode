package br.com.cafecode.strategy;

public class PrecoStrategyFactory {
    public static CalculadoraDePreco criar(PerfilCliente perfil){
        switch(perfil){
            case CLIENTE_COMUM: return new CalculadoraClienteComum();
            case CLIENTE_FIDELIDADE: return new CalculadoraClienteFidelidade();
            case CLIENTE_ESTUDANTE: return new CalculadoraClienteEstudante();
            case FUNCIONARIO: return new CalculadoraFuncionario();
            case HAPPY_HOUR: return new CalculadoraHappyHour();
            default: throw new IllegalArgumentException("Perfil de cliente inválido.");
        }
    }
}
