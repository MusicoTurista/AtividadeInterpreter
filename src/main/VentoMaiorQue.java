package main;

public class VentoMaiorQue implements ExpressaoClima {

    private double valor;

    public VentoMaiorQue(double valor) {
        this.valor = valor;
    }

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return contexto.getVento() > valor;
    }
}
