import java.util.*;


public class Foreach {
    public static void main(String[] args) {
         List<Integer> lang = new ArrayList<>();
         lang.add(1);
         lang.add(2);
         lang.add(3);
         lang.add(4);
         lang.add(5);
         System.out.println(lang);
         System.out.println("The value of 2nd index is "+lang.get(2));
         lang.set(2,6);
         System.out.println(lang);
         lang.remove(2);
        
        System.out.println(lang);
        lang.sort(null);
        System.out.println(lang);
         System.out.println("The size of arraylist is " + lang.size());
         
        //for each 
        for(Integer i : lang){
            System.out.println("lang : " + i);
        }



    }
}
