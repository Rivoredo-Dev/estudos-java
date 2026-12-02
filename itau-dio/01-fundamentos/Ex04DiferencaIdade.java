// Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);  // Coleta de infos pessoa 1
        System.out.println("Qual o seu nome?");
        String nome1 = scanner.nextLine();
        System.out.printf("Qual a sua idade %s?\n", nome1);
        var idade1 = scanner.nextInt();
        
        scanner.nextLine(); // Joga fora o 'enter' que sobrou

        System.out.println("Qual o nome da outra pessoa?"); // Coleta de infos pessoa 2
        String nome2 = scanner.nextLine();
        System.out.printf("Qual a sua idade %s?\n", nome2);
        var idade2 = scanner.nextInt();

        var diferenca = idade1 - idade2;

        System.out.printf("A diferença de idade de %s para %s é de %s anos", nome1, nome2, Math.abs(diferenca));
    }
}
