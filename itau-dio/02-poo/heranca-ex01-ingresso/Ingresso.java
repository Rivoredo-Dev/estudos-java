    public class Ingresso {
        //Propriedades da classe
        private double valor;
        private String nomefilme;
        private String narracao;

        //Construtor para valor, nome do filme e narração
        public Ingresso(double valor, String nomefilme, String narracao){
            this.valor = valor;
            this.nomefilme = nomefilme;
            this. narracao = narracao;
        }

        //Getter do valor do Ingresso Original
        public double getValorIngresso() {
            return valor;
        }
        //Getter do valor do ingresso após passagens
        public double getValorReal() {
            return valor;
        }

    }
