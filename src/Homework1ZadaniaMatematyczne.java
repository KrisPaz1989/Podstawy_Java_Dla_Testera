import java.util.Scanner;

public class Homework1ZadaniaMatematyczne {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj  pierwszą liczbę");
        int firstNumber = scanner.nextInt();
        System.out.println("Podaj drugą liczbę");
        int secondNumber = scanner.nextInt();
        int resultAddition = firstNumber + secondNumber;
        int resultMultiplication = firstNumber * secondNumber;
        System.out.println("Wynik dodawania dla tych liczb to " + resultAddition);
        System.out.println("Wynik mnożenia dla tych liczb to " + resultMultiplication);
    }
}
