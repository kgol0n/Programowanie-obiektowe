package e2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Kalkulator {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        while(true){
            try {
                System.out.println("Podaj a: ");
                int a = scanner.nextInt();
                System.out.println("Podaj b: ");
                int b = scanner.nextInt();
                System.out.println(a / b);
                break;
            } catch(ArithmeticException e){
                System.out.println("Nie dziel przez zero!");
            } catch (InputMismatchException e){
                System.out.println("Podaj poprawnie cyfre.");
                scanner.nextLine();
            }
        }
    }
}
