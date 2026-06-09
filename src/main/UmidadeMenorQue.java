package main;

public class UmidadeMenorQue implements ExpressaoClima {

    private double valor;

    public UmidadeMenorQue(double valor) {
        this.valor = valor;
    }

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return contexto.getUmidade() < valor;
    }
}
