package lab5q4ppp;

import java.util.ArrayList;
import java.util.List;

public class Acao {
    private String codigo;
    private double preco;
    private List<StockObserver> investidores = new ArrayList<>();

    public Acao(String codigo, double preco) {
        this.codigo = codigo;
        this.preco = preco;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPreco() {
        return preco;
    }

    public void registrarInvestidor(StockObserver o) {
        investidores.add(o);
    }

    public void removerInvestidor(StockObserver o) {
        investidores.remove(o);
    }

    public void setPreco(double preco) {
        this.preco = preco;
        notificarInvestidores();
    }

    private void notificarInvestidores() {
        for (StockObserver o : new ArrayList<>(investidores)) {
            o.atualizar(this);
        }
    }
}