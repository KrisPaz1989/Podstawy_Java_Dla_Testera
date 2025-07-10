// Wypisz liczby z zakresu 1-100 podzielne przez 3
// Odwrócić elementy tablicy [1,3,5] -> [5,3,1]
// odwracanie tablicy zdarza się na rozmowie kwalifikacyjnej

public class Homework3WeryfikacjaPętli {

    public static void main(String[] args) {

        int number = 100;
        for (int i = 1; i <= 100; i++){
            if (i%3==0){
                System.out.println("Jestem podzielna przez 3 : " + i);
            }
        }

       /* int[] numbers = new int[] {1,3,5};

        for (int i=numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }*/

        int[] numbers = new int[] {1,3,5,7,0};

        for (int i =0; i < (numbers.length/2); i++) {
            int temp = numbers[i]; //zmienna tymczasowa dla i=0 1 i=1 3
            numbers[i] = numbers[numbers.length - 1-i]; // 4 -> 0 3=>7
            numbers[numbers.length - 1-i] = temp; //1 numbers[3] =3
        }

        for (int i=0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }

}
