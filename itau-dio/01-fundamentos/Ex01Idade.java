//Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem: "Ola ´Fulano´ você tem X anos"
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Qual é o seu nome?");
        String nome = scanner.nextLine();
        System.out.println("Qual é o seu ano de nascimento?");
        var idade = 2026 - (scanner.nextInt());

        System.out.printf("Olá %s você tem %s anos", nome, idade);
    }
}
