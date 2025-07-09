public class InstrukcjaSterującaSwitch {

    public static void main(String[] args) {
        String meal = "Frytki";

        switch (meal){
            case "Pizza":
                System.out.println("Cena to 22 zł");
                break;
            case "Łosoś":
                System.out.println("Cena to 30 zł");
                break;
            case "Frytki":
                System.out.println("cena to 9 zł");
                break;
            default:
                System.out.println("Brak dania w karcie");
        }
    }
}
