package lab5q4ppp;

public class AcaoBroker {
    public void comprar(Acao acao, Investidor investidor) {
        System.out.println("Broker executou COMPRA da ação " + acao.getCodigo() + " para o investidor " + investidor.getNome());
    }

    public void vender(Acao acao, Investidor investidor) {
        System.out.println("Broker executou VENDA da ação " + acao.getCodigo() + " para o investidor " + investidor.getNome());
    }
}