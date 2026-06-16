//1.containsAll()
//2.retainAll()
//3.removeAll()
import java.util.*;
public class ContainsAll {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> listt = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
         listt.add(1);
        listt.add(2);
        listt.add(3);
        listt.add(4);
        listt.add(8);
        System.out.println("Does the list contain all ele of listt? " +list.containsAll(listt));
         System.out.println("the intersection of list and listt is" +list.retainAll(listt) );












    }
}
