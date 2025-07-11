public class MetodyTest {

    public static void main(String[] args) {
        Metody metody = new Metody();
        /*metody.policzWynik();
        int result = metody.pobierzWynik();
        int result2 = result *2;
        System.out.println("REzultat przed mnożeniu to: " + result);
        System.out.println("REzultat po mnożeniu to: " + result2);*/

        metody.policzWynikParam(2);
        metody.policzWynikParam(100);
        metody.policzWynikParam(23);

        metody.add(2,8);
    }
}
