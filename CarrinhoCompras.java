package lab5q2ppp;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {
    private List<Item> itens = new ArrayList<>();

    public void adicionaItem(Item item) {
        itens.add(item);
    }

    public void removeItem(Item item) {
        itens.remove(item);
    }

    public double calculaTotal() {
        double total = 0;
        for (Item item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public double calculaFrete(FreteStrategy freteStrategy) {
        return freteStrategy.calcular(calculaTotal());
    }

    public void realizaPagamento(PagamentoStrategy pagamentoStrategy, FreteStrategy freteStrategy) {
        double totalComFrete = calculaTotal() + calculaFrete(freteStrategy);
        pagamentoStrategy.pagar(totalComFrete);
    }
}