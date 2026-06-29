package lab5q3ppp;

import java.util.ArrayList;
import java.util.List;

public class CentralEstacaoTempo {
    private List<WeatherObserver> observadores = new ArrayList<>();
    private double temperatura;
    private double umidade;
    private double velocidadeVento;

    public void registrarObservador(WeatherObserver o) {
        observadores.add(o);
    }

    public void removerObservador(WeatherObserver o) {
        observadores.remove(o);
    }

    public void notificarObservadores() {
        for (WeatherObserver o : observadores) {
            o.atualizar(temperatura, umidade, velocidadeVento);
        }
    }

    public void setMedicoes(double temperatura, double umidade, double velocidadeVento) {
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.velocidadeVento = velocidadeVento;
        notificarObservadores();
    }
}