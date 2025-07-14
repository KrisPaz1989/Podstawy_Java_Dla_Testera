public class AutoTest {
    public static void main(String[] args) {

        Auto mercedes = new Auto("Fiat", "Panda", 1998, 200456);
     /*   mercedes.marka = "Mercedes";
        mercedes.model = "Klasa S";
        mercedes.rok = 2025;
        mercedes.przebieg = 1500;*/



        mercedes.jedz();
        mercedes.hamuj();
        mercedes.info();

    }
}
