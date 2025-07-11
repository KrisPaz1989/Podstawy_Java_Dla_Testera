public class KalkulatorMetody {

    public int dodawanie(int firstNumber, int secondNumber) {
        System.out.println("Wynik dodawania to: " + (firstNumber + secondNumber));
        return firstNumber + secondNumber;
    }

    public int odejmowanie(int firstNumber, int secondNumber) {
        System.out.println("Wynik odejmowania to: " + (firstNumber - secondNumber));
        return firstNumber - secondNumber;
    }

    public int mnozenie(int firstNumber, int secondNumber) {
        System.out.println("Wynik mnożenia to: " + (firstNumber * secondNumber));
        return firstNumber * secondNumber;
    }

    public int dzielenie(int firstNumber, int secondNumber) {
        System.out.println("Wynik dzielenia to: " + (firstNumber / secondNumber));
        return firstNumber / secondNumber;
    }

    public int modulo  (int firstNumber, int secondNumber) {
        System.out.println("Wynik reszty z dzielenia to: " + (firstNumber % secondNumber));
        return firstNumber % secondNumber;
    }
}
