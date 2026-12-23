/*1. Crie uma hierarquia de classes para tratar os tipos de ingresso que podem ser comercializados em um cinema. O ingresso deve ter um
valor, nome do filme e informar se é dublado ou legendado. A partir desse ingresso devem ser criados os tipos Meia entrada e ingresso
família. Cada ingresso deve ter um método que retorna o seu valor real ( baseado no valor informado na criação do ingresso) para os
de meia entrada o seu valor deve ser de metade do valor, para os ingressos família deve-se retornar o valor multiplicado pejo número
de pessoas e fornecer um desconto de 5% quando o numero de pessoas for maior que 3
*/

public class Main {
    public static void main(String[] args) {

        Ingresso ing1 = new Ingresso(20,"Vingadores", "Dublado");
        IngressoFamilia ing2 = new IngressoFamilia(20,"Sonic", "Legendado", 4);
        MeiaEntrada ing3 = new MeiaEntrada(40, "Duna", "Dublado");
        IngressoFamilia ing4 = new IngressoFamilia(20,"Angry Birds", "Dublado", 3);

        System.out.println(ing1.getValorReal());
        System.out.println(ing2.getValorReal());
        System.out.println(ing3.getValorReal());
        System.out.println(ing4.getValorReal());



    }

}
