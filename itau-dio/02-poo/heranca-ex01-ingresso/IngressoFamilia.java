public class IngressoFamilia extends Ingresso{
    private int npessoas;
    public IngressoFamilia(double valor, String nomefilme, String narracao, int npessoas){
        super(valor, nomefilme, narracao);
        this.npessoas = npessoas;
    }
    @Override
    public double getValorReal() {
        if(npessoas > 3) return (getValorIngresso() * npessoas) * 0.95;
        else return getValorIngresso() * npessoas;
    }
}
