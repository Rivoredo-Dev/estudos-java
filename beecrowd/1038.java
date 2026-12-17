import java.io.IOException;
import java.util.Scanner;

public class Main {
 
    public static void main(String[] args) throws IOException {
        var scanner = new Scanner(System.in);
        
        int X = scanner.nextInt();
        int Y = scanner.nextInt();
        double price = 0;
        switch (X){
            case 1 -> price = 4;
            case 2 -> price = 4.5;
            case 3 -> price = 5;
            case 4 -> price = 2;
            case 5 -> price = 1.5;
        }
        
        double total = price * Y;
        System.out.printf("Total: R$ %.2f\n", total);
        
 
    }
 
}
