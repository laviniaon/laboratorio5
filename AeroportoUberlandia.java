package lab5q3ppp;

public class AeroportoUberlandia implements WeatherObserver {
    @Override
    public void atualizar(double temperatura, double umidade, double velocidadeVento) {
        System.out.println("Aeroporto de Uberlândia: Monitorando rajadas de vento atuais: " + velocidadeVento + " km/h.");
    }
}