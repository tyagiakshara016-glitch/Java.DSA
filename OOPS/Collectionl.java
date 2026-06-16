import java.util.*;
//Array List 

public class Collectionl {
    public static void main(String[]args){
        List<String> codingLanguages = new ArrayList<>();
        codingLanguages.add("Java");
        codingLanguages.add("Python");
        codingLanguages.add("C++");
        codingLanguages.add("C");
           //2. Add at a specific index
        codingLanguages.add(1 , "Akshuu");
        codingLanguages.add(3, "Akshu");
        System.out.println(codingLanguages);
        System.out.println("The value of 2nd index is "+codingLanguages.get(2));
        codingLanguages.set(2,"Anancoda");
        System.out.println(codingLanguages);
        //remove
        codingLanguages.remove(2);
        
        System.out.println(codingLanguages);
        //sorting
        
        Collections.sort(codingLanguages);
        System.out.println(codingLanguages);

        codingLanguages.sort(null);
        System.out.println(codingLanguages);

        System.out.println("The size of arraylist is " + codingLanguages.size());
        //for each 
        for(String s: codingLanguages)
        {
          System.out.println("lang: " + s);
         }
    }
}
