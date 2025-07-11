public class UserTest {

    public static void main(String[] args) {
        /*User user = new User();*/
        User user = new User("Zyga", "QWETRRET");

      /*  user.username = "Bartek";
        user.password = "WERTTY";*/
        System.out.println(user.username);
        System.out.println(user.password);
        user.sayHello();
    }
}
