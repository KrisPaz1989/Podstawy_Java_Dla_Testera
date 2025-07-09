import java.util.Scanner;

public class HomeworkExtraOperatoryPorównania {

    public static void main(String[] args) {
        /*int firstNumber = 4;
        int secondNumber = 6;*/

        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj  pierwszą liczbę");
        int firstNumber = scanner.nextInt();
        System.out.println("Podaj drugą liczbę");
        int secondNumber = scanner.nextInt();
        /*boolean result = secondNumber > firstNumber;

        System.out.println(result);*/
        System.out.println("Czy pierwsza liczba jest równa drugiej? " + (firstNumber == secondNumber));
        System.out.println("Czy pierwsza liczba jest rózna od drugiej? " + (firstNumber != secondNumber));
        System.out.println("Czy pierwsza liczba jest większa od drugiej? " + (firstNumber > secondNumber));
        System.out.println("Czy pierwsza liczba jest mniejsza od drugiej? " + (firstNumber < secondNumber));
        System.out.println("Czy pierwsza liczba jest większa lub równa od drugiej? " + (firstNumber >= secondNumber));
        System.out.println("Czy pierwsza liczba jest mniejsza lub równa od drugiej? " + (firstNumber <= secondNumber));
    }
}
