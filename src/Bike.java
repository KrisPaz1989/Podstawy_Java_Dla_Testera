public class Bike implements Vehicle {


    @Override
    public void jazda(int speed) {
        System.out.println("Jadę rowerem z predkością " + speed);
    }

    @Override
    public void stop() {
        System.out.println("hamuje rowerem! Naciskam mocno na pedały");
    }

    @Override
    public String info() {
        return "Rower";
    }

    public void zatankuj() {
        System.out.println("Aby mieć dużo siły muszę zjeść obaid");
    }
}
