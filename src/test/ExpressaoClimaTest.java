package test;

import main.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExpressaoClimaTest {

    @Test
    void deveInterpretarChuva() {

        ContextoClima contexto = new ContextoClima(true, 20, 10, 50);

        ExpressaoClima expressao = new Chuva();

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarTemperaturaMaiorQue() {

        ContextoClima contexto = new ContextoClima(false, 42, 10, 50);

        ExpressaoClima expressao = new TemperaturaMaiorQue(40);

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarVentoMaiorQue() {

        ContextoClima contexto = new ContextoClima(false, 20, 80, 50);

        ExpressaoClima expressao = new VentoMaiorQue(60);

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarUmidadeMenorQue() {

        ContextoClima contexto = new ContextoClima(false, 20, 10, 15);

        ExpressaoClima expressao = new UmidadeMenorQue(20);

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarExpressaoE() {

        ContextoClima contexto = new ContextoClima(true, 25, 80, 50);

        ExpressaoClima expressao = new E(new Chuva(), new VentoMaiorQue(60));

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarExpressaoOu() {

        ContextoClima contexto = new ContextoClima(false, 45, 20, 50);

        ExpressaoClima expressao = new Ou(new Chuva(), new TemperaturaMaiorQue(40));

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarExpressaoNao() {

        ContextoClima contexto = new ContextoClima(false, 20, 10, 50);

        ExpressaoClima expressao = new Nao(new Chuva());

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void deveInterpretarExpressaoComplexa() {

        ContextoClima contexto = new ContextoClima(true, 30, 90, 50);

        ExpressaoClima expressao = new Ou(new E(new Chuva(), new VentoMaiorQue(80)), new TemperaturaMaiorQue(45));

        assertTrue(expressao.interpretar(contexto));
    }

    @Test
    void naoDeveInterpretarExpressaoComplexa() {

        ContextoClima contexto = new ContextoClima(false, 30, 40, 50);

        ExpressaoClima expressao = new Ou(new E(new Chuva(), new VentoMaiorQue(80)), new TemperaturaMaiorQue(45));

        assertFalse(expressao.interpretar(contexto));
    }
}