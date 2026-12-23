public class MeiaEntrada extends Ingresso {

    public MeiaEntrada(double valor, String nomefilme, String narracao){
        super(valor, nomefilme, narracao);
    }

    @Override
    public double getValorReal() {
        return getValorIngresso() / 2;
    }
}
