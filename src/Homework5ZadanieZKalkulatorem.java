import java.util.Scanner;
// napisz program, który poprosi użytkownika o 2 liczby, a następnie wykona na nich podstawowe operacje metematyczne

public class Homework5ZadanieZKalkulatorem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj  pierwszą liczbę");
        int firstNumber = scanner.nextInt();
        System.out.println("Podaj drugą liczbę");
        int secondNumber = scanner.nextInt();

        KalkulatorMetody kalkulatorMetody = new KalkulatorMetody();

        kalkulatorMetody.dodawanie(firstNumber,secondNumber);
        kalkulatorMetody.odejmowanie(firstNumber,secondNumber);
        kalkulatorMetody.mnozenie(firstNumber,secondNumber);
        kalkulatorMetody.dzielenie(firstNumber,secondNumber);
        kalkulatorMetody.modulo(firstNumber,secondNumber);



    }
}
