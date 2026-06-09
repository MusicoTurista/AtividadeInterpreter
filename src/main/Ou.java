package main;

public class Ou implements ExpressaoClima {

    private ExpressaoClima esquerda;
    private ExpressaoClima direita;

    public Ou(ExpressaoClima esquerda, ExpressaoClima direita) {

        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return esquerda.interpretar(contexto) || direita.interpretar(contexto);
    }
}