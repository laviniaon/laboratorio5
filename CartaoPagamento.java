package lab5ppp;

public class CartaoPagamento implements PagamentoStrategy {
    @Override
    public void pagar(double total) {
        System.out.println("Pagamento de R$" + total + " realizado via Cartão de Crédito.");
    }
}
