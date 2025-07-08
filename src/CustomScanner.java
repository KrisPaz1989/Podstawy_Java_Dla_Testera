import java.util.Scanner;

public class CustomScanner {

   /* public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj swoje imię i zatwierdź przyciskiem Enter");
        String name = scanner.nextLine();
        System.out.println("Czesc " + name + " !");
    }*/

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj swoje pierwsze liczbe");
        int firstNumber = scanner.nextInt();
        int result = firstNumber * firstNumber;
        System.out.println("Kwadrat tej liczby to " + result);
    }
}
