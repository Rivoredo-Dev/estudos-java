import java.util.Scanner;

public class ValidaCodigoAgencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String codigoInformado = scanner.nextLine();
        String codigoEsperado = scanner.nextLine();

        System.out.println(codigoEsperado.equals(codigoInformado) ? "ACESSO LIBERADO" : "ACESSO NEGADO");

        scanner.close();
    }
}
