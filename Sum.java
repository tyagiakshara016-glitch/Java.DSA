import java.util.*;

public class Sum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int n = sc.nextInt();
        int sum = 0;

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        // Input elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            sum = sum+arr[i];
        }


        // Print elements
        System.out.println(" sum of Array elements are:");
        
            System.out.println(sum);
        

        sc.close();
    }
} 
    

