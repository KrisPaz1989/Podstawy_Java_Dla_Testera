// Operatory matematyczne umożliwiają wykoannie podstawowych operacji matematycznych
public class OperatoryMatematyczne {

    public static void main(String[] args) {
        int firstNumber = 4;
        int secondNumber = 6;
        float thirdNumber = 4.0F;

        int addition = firstNumber + secondNumber;
        int subtraction = firstNumber - secondNumber;
        int multiplication = firstNumber * secondNumber;
        float division = thirdNumber/secondNumber;
        int mod = secondNumber%firstNumber;  // ilerazy 4 mieści się w 6 (czyli 1) zwróciona jest reszta z dzielenia = 2

        /*System.out.println("Wynik dodawania " + addition);
        System.out.println("Wynik odejmowania: " + subtraction);
        System.out.println("Wynik mnożenia: " + multiplication);
        System.out.println("Wynik dzielenia: " + division);
        System.out.println("Reszta z dzielenia (modulo): " + mod);*/

        firstNumber += secondNumber;  // firstNumber = firstNumber + secondNumber
        System.out.println("Po dodaniu: " + firstNumber);  // 10

        firstNumber -= secondNumber;  // firstNumber = firstNumber - secondNumber
        System.out.println("Po odejmowaniu: " + firstNumber);  // 4

        firstNumber *= secondNumber;  // firstNumber = firstNumber * secondNumber
        System.out.println("Po mnożeniu: " + firstNumber);

        firstNumber /= secondNumber;  // firstNumber = firstNumber / secondNumber
        System.out.println("Po dzieleniu: " + firstNumber);

        firstNumber %= secondNumber;  // firstNumber = firstNumber % secondNumber
        System.out.println("Po modulo: " + firstNumber);
    }

}
