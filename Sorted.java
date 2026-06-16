public class Sorted {
    public static void main(String[] args) {
        int[ ] arr = {1,2,3,4,5};
        boolean sorted = false;
        for(int i=0;i<5;i++){
            if(arr[i]<arr[i+1]){
                sorted =true;
                break;
            }
        }
        if(sorted){
            System.err.println("array is sorted");
        }else{
            System.out.println("array is not sorted");
        }
    }
}
