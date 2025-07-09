public class OperatoryLogiczne {

    public static void main(String[] args) {

        boolean firstValue = 2 > 1;
        boolean secondValue = 2 < 1;
        boolean thirdValue = false;
        boolean fourthValue = true;

        // && operator "i" - zwróci true gdy wyrażenia składowe są równe true
        System.out.println(firstValue && secondValue);
        System.out.println(firstValue && fourthValue);
        System.out.println(secondValue&& thirdValue);

        // || lub -> true gdy jedno wyrażenie składowe jest róne true
        System.out.println(firstValue || secondValue);
        System.out.println(firstValue || fourthValue);
        System.out.println(secondValue || thirdValue);

        // ! negacja - zwraca wartość przeciwną do wyrażenia przed którym się znajduje
        System.out.println(!firstValue);  //false
        System.out.println(!thirdValue); // true
        System.out.println(!firstValue && secondValue); //true



    }
}
