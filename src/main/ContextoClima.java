package main;

public class ContextoClima {

    private boolean chuva;
    private double temperatura;
    private double vento;
    private double umidade;

    public ContextoClima(boolean chuva, double temperatura, double vento, double umidade) {

        this.chuva = chuva;
        this.temperatura = temperatura;
        this.vento = vento;
        this.umidade = umidade;
    }

    public boolean isChuva() {
        return chuva;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getVento() {
        return vento;
    }

    public double getUmidade() {
        return umidade;
    }
}
