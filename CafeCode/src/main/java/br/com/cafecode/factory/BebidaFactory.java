package br.com.cafecode.factory;

public class BebidaFactory {
    public static Bebida criar(TipoBebida tipo) throws Exception{
        if(tipo == null) {
            throw new Exception("Tipo de bebida não pode ser nulo");
        }

        return switch(tipo) {
            case ESPRESSO -> new Espresso();
            case CAPPUCCINO -> new Cappuccino();
            case LATTE -> new Latte();
            case CHOCOLATE_QUENTE -> new ChocolateQuente();
            case CHAFRETE -> new Chafrete();
        };
    }
}
