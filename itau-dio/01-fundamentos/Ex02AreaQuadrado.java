//Escreva um código que receba o tamanho do lado de um quadrado, e calcule sua área e exiba na tela.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Qual o lado do quadrado?");
        var lado = scanner.nextDouble();
        double area = Math.pow(lado, 2);
        System.out.printf("Área = %s\n", area);
    }
}
