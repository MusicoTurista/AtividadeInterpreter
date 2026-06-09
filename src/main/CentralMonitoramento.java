package main;

import java.util.ArrayList;
import java.util.List;

public class CentralMonitoramento {

    private List<RegraAlerta> regras = new ArrayList<>();

    public void adicionarRegra(RegraAlerta regra) {
        regras.add(regra);
    }

    public void monitorar(ContextoClima contexto) {

        for (RegraAlerta regra : regras) {

            if (regra.verificar(contexto)) {

                System.out.println("ALERTA: " + regra.getNome());
            }
        }
    }
}
