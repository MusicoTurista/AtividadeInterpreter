package main;

public class Chuva implements ExpressaoClima {

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return contexto.isChuva();
    }
}
