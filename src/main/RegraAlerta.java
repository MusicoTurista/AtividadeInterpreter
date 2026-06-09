package main;


public class RegraAlerta {

    private String nome;
    private ExpressaoClima expressao;

    public RegraAlerta(String nome, ExpressaoClima expressao) {

        this.nome = nome;
        this.expressao = expressao;
    }

    public boolean verificar(ContextoClima contexto) {
        return expressao.interpretar(contexto);
    }

    public String getNome() {
        return nome;
    }
}
