package lab5q2ppp;
public class Main {
    public static void main(String[] args) {
        CarrinhoCompras carrinho = new CarrinhoCompras();
        carrinho.adicionaItem(new Item("Notebook", 3500.00));

        carrinho.realizaPagamento(new PixPagamento(), new SedexFrete());
    }
}