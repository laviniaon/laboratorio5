package lab5q3ppp;

public class Main{
    public static void main(String[] args) {
        CentralEstacaoTempo cet = new CentralEstacaoTempo();
        
        PrefeituraUberlandia prefeitura = new PrefeituraUberlandia();
        AeroportoUberlandia aeroporto = new AeroportoUberlandia();

        cet.registrarObservador(prefeitura);
        cet.registrarObservador(aeroporto);

        cet.setMedicoes(28.5, 25.0, 45.2);
    }
}