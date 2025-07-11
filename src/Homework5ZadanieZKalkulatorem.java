import java.util.Scanner;

public class Homework5ZadanieZKalkulatorem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj  pierwszą liczbę");
        int firstNumber = scanner.nextInt();
        System.out.println("Podaj drugą liczbę");
        int secondNumber = scanner.nextInt();

        int resultAddition = firstNumber + secondNumber;
        int resultSubstraction = firstNumber - secondNumber;
        int resultMultiplication = firstNumber * secondNumber;
        int resultDivision = firstNumber / secondNumber;
        int modulo = firstNumber % secondNumber;


        System.out.println("Wynik dodawania dla tych liczb to " + resultAddition);
        System.out.println("Wynik mnożenia dla tych liczb to " + resultMultiplication);
        System.out.println("Wynik odejmowania dla tych liczb to " + resultSubstraction);
        System.out.println("Wynik dzielenia dla tych liczb to " + resultDivision);
        System.out.println("Wynik modulo dla tych liczb to " + modulo);
    }
}
