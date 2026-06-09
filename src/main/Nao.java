package main;

public class Nao implements ExpressaoClima {

    private ExpressaoClima expressao;

    public Nao(ExpressaoClima expressao) {
        this.expressao = expressao;
    }

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return !expressao.interpretar(contexto);
    }
}
