public class Truck implements Vehicle {

    @Override
    public void jazda(int speed) {
        System.out.println("Jadę ciężarówką z predkością " + speed);
    }

    @Override
    public void stop() {
        System.out.println("Hamuję ciężarówką!");
    }

    @Override
    public String info() {
        return "Ciężerówka";
    }


}
