package test;

import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegraAlertaTest {

    @Test
    void deveDispararAlertaTempestade() {

        ContextoClima contexto = new ContextoClima(true, 25, 70, 60);

        RegraAlerta alerta = new RegraAlerta("Tempestade", new E(new Chuva(), new VentoMaiorQue(60)));

        assertTrue(alerta.verificar(contexto));
    }

    @Test
    void naoDeveDispararAlertaTempestade() {

        ContextoClima contexto = new ContextoClima(true, 25, 50, 60);

        RegraAlerta alerta = new RegraAlerta("Tempestade", new E(new Chuva(), new VentoMaiorQue(60)));

        assertFalse(alerta.verificar(contexto));
    }
}
