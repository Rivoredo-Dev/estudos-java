/*Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro
e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares
(de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e
em ordem decrescente;
*/

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro numero:");
        var number1 = scanner.nextInt();
        int number2 = 0;

        do {
            System.out.printf("Digite um segundo numero maior que %s:\n", number1);
            number2 = scanner.nextInt();
            if (number2 < number1) System.out.printf("O numero %s é menor que %s\n", number2, number1);
        } while (number2 < number1);

        System.out.println("Par ou impar?");
        var tipo = scanner.next();
        if (tipo.equalsIgnoreCase("par")) {
            for (var i = number2; i >= number1; i--) {
                if (i % 2 == 0) System.out.printf("%s ", i);
            }
        }
        if (tipo.equalsIgnoreCase("impar")) {
            for (var i = number2; i >= number1; i--) {
                if (i % 2 != 0) System.out.printf("%s ", i);
            }
        }
    }
}
