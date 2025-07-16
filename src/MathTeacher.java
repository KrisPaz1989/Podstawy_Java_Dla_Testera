public class MathTeacher extends Person {

    public String school;

    public MathTeacher(String name, int age) {
        super(name, age);
        this.school = school;
    }

    public void walk(){
        super.walk();
        System.out.println("I walk vey fast!");
    }

    public void teachMath () {
        walk();
        eat();
        System.out.println("I'm teaching math!");
    }

    public void sayHello() {
        System.out.println("Hello my name is " + name);
        System.out.println("Hi I am " + age);
    }
}
