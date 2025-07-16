package identifiers.second;

import identifiers.first.Parent;

// klasa potomna w innej paczce nie ma dostepu do pól "private" oraz domyślnych (samo void)
public class Child extends Parent {
    public void testIdentifier(){
        System.out.println(first);
        //System.out.println(second);
        System.out.println(third);


        firstMethod();
       // secondMethod();
        thirdMethod();
    }
}
