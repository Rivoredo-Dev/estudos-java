/*
Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números,
a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto
diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um número inicial:");
        var ninicial = scanner.nextInt();
        if (ninicial == 0){
            System.out.println("Não existe divisão por 0");
            return;
        }

        int numero = 0;
        do {
            System.out.println("Digite um número:");
            numero = scanner.nextInt();
            if (numero < ninicial) System.out.println("numero ignorado");

        }while(numero % ninicial == 0 || numero < ninicial);


    }
}
