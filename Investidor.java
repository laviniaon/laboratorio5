package lab5q4ppp;

public class Investidor implements StockObserver {
    private String nome;
    private double limiteMinimo;
    private double limiteMaximo;
    private AcaoBroker broker;

    public Investidor(String nome, double limiteMinimo, double limiteMaximo, AcaoBroker broker) {
        this.nome = nome;
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
        this.broker = broker;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void atualizar(Acao acao) {
        System.out.println("Investidor " + nome + " notificado: Ação " + acao.getCodigo() + " mudou para R$" + acao.getPreco());
        
        if (acao.getPreco() >= limiteMaximo) {
            broker.vender(acao, this);
            acao.removerInvestidor(this);
        } else if (acao.getPreco() <= limiteMinimo) {
            broker.comprar(acao, this);
        }
    }
}