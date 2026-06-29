package lab5q4ppp;

public class Main{
    public static void main(String[] args) {
        AcaoBroker broker = new AcaoBroker();
        Acao petr4 = new Acao("PETR4", 30.0);

        Investidor i1 = new Investidor("Lavínia", 25.0, 35.0, broker);
        Investidor i2 = new Investidor("Lucas", 28.0, 32.0, broker);

        petr4.registrarInvestidor(i1);
        petr4.registrarInvestidor(i2);

        petr4.setPreco(31.0);
        petr4.setPreco(36.0);
    }
}