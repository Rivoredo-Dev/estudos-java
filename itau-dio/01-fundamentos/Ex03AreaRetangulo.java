// Escreva um código que receba a base e a altura de um retangulo, calcule sua área e exiba na tela
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Qual a base do retangulo?");
        var base = scanner.nextDouble();
        System.out.println("Qual a altura do retangulo?");
        var altura = scanner.nextDouble();
        double area = base * altura;
        System.out.printf("Área = %s\n", area);
    }
}
