public class PersonTest {
    public static void main(String[] args) {
        MathTeacher teacher = new MathTeacher("Tom", 29);
        teacher.name = "Tom";
        teacher.age = 38;
        teacher.school = "Colegiun Humanum";
        teacher.walk();
       // teacher.eat();
    //  teacher.sayHello();

        Footballer footballer = new Footballer("Zenek", 44, "KS Wieczysta");
        footballer.name = "Mike";
        footballer.age = 44;
        footballer.footballClub = "KS Wieczysta";
        footballer.walk();
       //p footballer.eat();
       // footballer.playFootball();
    }
}
