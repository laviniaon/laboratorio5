package lab5q2ppp;

public class PixPagamento implements PagamentoStrategy {
    @Override
    public void pagar(double total) {
        System.out.println("Pagamento de R$" + total + " realizado via Pix.");
    }
}