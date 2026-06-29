package lab5q2ppp;

public class NormalFrete implements FreteStrategy {
    @Override
    public double calcular(double totalCarrinho) {
        return 10.0;
    }
}