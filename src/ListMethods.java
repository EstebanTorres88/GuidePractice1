import java.util.ArrayList;
import java.util.List;

public class ListMethods {

    public static void main(String[] args) {
        List<Number> list2 = new ArrayList<>();
        list2.add(5);
        list2.add(6);
        list2.add(7);
        list2.add(8);

        System.out.println("Getting element at index 2 of list2" + list2.get(2));

        list2.set(0, 88);
        list2.add(1, 89);

        System.out.println("Index of element 7 in list 2" + list2.indexOf(7));


    }

}
