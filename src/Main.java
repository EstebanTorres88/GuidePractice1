import java.util.ArrayList;
import java.util.Collection;

public class Main {
    public static void main(String[] args) throws Exception {
        Collection <Number> list1 = new ArrayList<>();
        Collection <Number> list2 = new ArrayList<>();

        System.out.println("Is list empty?: " + list1.isEmpty());
        System.out.println("Size of lista1: " + list1.size());

        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);


        System.out.println("Is list1 empty?: " +list1.isEmpty());
        System.out.println("Size of list1: " + list1.size());



        list2.add(5);
        list2.add(6);
        list2.add(7);
        list2.add(8);



        list2.addAll(list1);


        System.out.println("Does list1 contains number 2: ?" + list1.contains(2));
        System.out.println("Does list2 containsAll list1?: " +list2.containsAll(list1));


        System.out.println("Does list1 equals list2: "  + list1.equals(list2));



        list2.remove(0);
        list2.removeAll(list1);

        

        
        
    }
}
