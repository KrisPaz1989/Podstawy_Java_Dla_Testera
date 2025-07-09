public class PętlaFor {

    public static void main(String[] args) {

        int number = 100;
        // i to specjalna wartość sterująca
        for (int i = 0; i < 100; i = i+2) {
            System.out.println(i);
        }
        for (int i = 0; i < 100; i++){
            if (i%5==0){
            System.out.println(i);
            }
        }
        for (int q = 0; q <number;q++) {
            System.out.println("Będę uczył się  automatyzacji");
        }
        for (int sth = 0; sth < 300; sth++) {
            System.out.println("Będę się uczył automatyzacji jeszcze więcej");
        }
    }
}
