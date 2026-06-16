import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Setfunction {
    public static void main(String[] args) {
        Set<String> cars = new HashSet<>();
        Set<String> carss = new TreeSet<>();
        //adding values in the tree
        cars.add("Maruti");
        cars.add("Toyato");
        cars.add("Kia");
        System.out.println(cars);

        carss.add("Maruti");
        carss.add("Toyato");
        carss.add("Kia");
        System.out.println(carss);

        if(cars.contains("Maruti")){
            System.out.println("Maruti is present");
        }
        for(String s : cars){
            System.out.println(s);
        }
        //you are given a list of integers that contain mainy duplicates i want to remove duplicates dont use if nd else 
//

        
        


    }
}

