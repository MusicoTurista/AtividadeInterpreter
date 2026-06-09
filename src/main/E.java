package main;

public class E implements ExpressaoClima {

    private ExpressaoClima esquerda;
    private ExpressaoClima direita;

    public E(ExpressaoClima esquerda, ExpressaoClima direita) {

        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(ContextoClima contexto) {
        return esquerda.interpretar(contexto) && direita.interpretar(contexto);
    }
}
