import java.io.IOException;
import java.util.Scanner;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class Main {
 
    public static void main(String[] args) throws IOException {
 
      var scanner = new Scanner(System.in);
       var A = scanner.nextInt();
       var B = scanner.nextInt();
       var C = scanner.nextInt();
       var D = scanner.nextInt();
       System.out.println((B > C && D > A && (C + D) > (A + B) && C > 0 && D > 0 && A % 2 == 0)? "Valores aceitos" : "Valores nao aceitos");
            
    }
 
}
