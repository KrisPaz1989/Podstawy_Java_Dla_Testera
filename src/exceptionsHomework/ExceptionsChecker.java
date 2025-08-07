package exceptionsHomework;

import javax.swing.*;
import java.util.Scanner;

public class ExceptionsChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj swój wiek: ");

        try {
            int wiek = scanner.nextInt();

            if (wiek < 0) {
                throw new InvalidAgeException("Wiek nie może być mniejszy od zera!");
            }

            if (wiek >= 18) {
                System.out.println("Jestem pełnoletni");
            } else {
                System.out.println("Nie jestem pełnoletni");
            }

        } catch (InvalidAgeException e) {
            System.out.println("Błąd: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Wprowadź poprawną liczbę całkowitą.");
        }

        scanner.close();
    }

  /*  public static void main(String[] args) {
        try {
            String input = JOptionPane.showInputDialog(null, "Podaj swój wiek:");

            if (input == null) {
                // Użytkownik kliknął "Anuluj" lub zamknął okno
                return;
            }

            int wiek = Integer.parseInt(input);

            if (wiek < 0) {
                throw new InvalidAgeException("Wiek nie może być mniejszy od zera!");
            }

            if (wiek >= 18) {
                JOptionPane.showMessageDialog(null, "Jestem pełnoletni");
            } else {
                JOptionPane.showMessageDialog(null, "Nie jestem pełnoletni");
            }

        } catch (InvalidAgeException e) {
            JOptionPane.showMessageDialog(null, "Błąd: " + e.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Wprowadź poprawną liczbę całkowitą.", "Błąd formatu", JOptionPane.ERROR_MESSAGE);
        }
    }*/


}
