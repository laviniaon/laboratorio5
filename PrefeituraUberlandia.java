package lab5q3ppp;

public class PrefeituraUberlandia implements WeatherObserver {
    @Override
    public void atualizar(double temperatura, double umidade, double velocidadeVento) {
        if (umidade < 30.0) {
            System.out.println("Defesa Civil de Uberlândia: Alerta de baixa umidade do ar (" + umidade + "%).");
        }
    }
}