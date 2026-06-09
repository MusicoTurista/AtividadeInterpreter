package main;

public class TemperaturaMaiorQue implements ExpressaoClima {

    private double valor;

    public TemperaturaMaiorQue(double valor) {
        this.valor = valor;
    }

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return contexto.getTemperatura() > valor;
    }
}
