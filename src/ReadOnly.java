public class ReadOnly {

    // alt + insert - to skrót klawiszowy umożliwiający dodawanie getter i setter
    private String name = "Mietek";

    public String getName() {
        return name + "jest ok";
    }

    public void setName (String name){

        this.name = name;

    }
}
