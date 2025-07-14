import javax.print.DocFlavor;

// Stwórz 3 obiekty klasy student. Przypisz wartosci do pol. Stwórz tablicę i dodaj studeów do tablicy
// Przejdz przez studentów w tablicy i wywołaj wszystkie 4 metody
public class Homework4Student1 {

    public static void main(String[] args) {

        String uczelnia = Student.nazwaUczelni;
        Student.infoUczelnia();

        Student zbigniew = new Student();
        zbigniew.imie = "Zbigniew";
        zbigniew.naziwsko = "Waligóra";
        zbigniew.email = "testmail@wp.pl";
        zbigniew.numerIndeksu = 12321;
        zbigniew.nick = "Zbyniu69";
        String uczelniaZbigniewa = zbigniew.nazwaUczelni;


        Student john = new Student();
        john.imie = "John";
        john.naziwsko = "Wick";
        john.email = "testmail123@wp.pl";
        john.numerIndeksu = 12332;
        john.nick = "Johan";

        Student zbyszek = new Student();
        zbyszek.imie = "Zbyszek";
        zbyszek.naziwsko = "Góra";
        zbyszek.email = "test123mail@wp.pl";
        zbyszek.nick = "Misio";
        zbyszek.numerIndeksu = 65444;

        Student[] students = new Student[3];
        students[0] = zbigniew;
        students[1] = john;
        students[2] = zbyszek;

        for (int i = 0; i < students.length; i++){
            students[i].podajEmail();
            students[i].podajNrIndeksu();
            students[i].zalogujSie();
            students[i].przedstawSie();
        }

    }
}
