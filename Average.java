public class Average {
    public static void main(String[]args){
    int sum = 0;    
    
    
    int[ ] arr= { 1,2,3,4,5};
    for(int i=0;i<5;i++){
        sum = sum+arr[i];
    }
    int av = sum/5;
    System.out.println("Average of no is:");
    System.out.println(av);

    
    
}
}
