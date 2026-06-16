import java.util.*;

public class Maps {
    public static void main(String[] args) {
        Map<Integer,String> Students = new HashMap<>(); 
        
        Students.put(13,"Dheeraj");
        Students.put(17,"Akshuu");
        Students.put(13,"sahil");
        Students.put(16,"Abhishek");
        System.out.println(Students);
        Students.put(12,"Shivam");
        System.out.println(Students);
        System.out.println("The value at the 13key "+ Students.get(13));
        for(Map.Entry<Integer , String> map: Students.entrySet()){
              System.out.println("The map is"+map.getKey()+"and the value is"+map.getValue());
        }
    }
}

