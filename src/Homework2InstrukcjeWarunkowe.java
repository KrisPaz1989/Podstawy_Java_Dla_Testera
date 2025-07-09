import java.util.Scanner;

/* Zapytaj użytkownika o wiek.
W przypadku gdy ma mniej niż 18 lat wypisz na ekranie informację, że nie może kupić alku.
Gdy ma więcej niż 18 lat to podziękuj za zakupy.
 */
public class Homework2InstrukcjeWarunkowe {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Witamy w naszym sklepie monopolowym. Proszę podać swój wiek i zatwierdzić przyciskiem 'enter'");
        int age = scanner.nextInt();

        if (age < 18 && age > 0) {
            System.out.println("Przykro nam, ale jesteś za młody na zakup alokoholu. Wróc do nas w przyszłości ;)");
        }
        else if (age < 0){
            System.out.println("Wprowadz poprawną wartość");
        }
        else {
            System.out.println("Dziękujemy za Twoje zakupy");}
    }
}
