import java.util.*;
@FunctionalInterface
interface Calculator{
    int operator(int a,int b);
}
class Tc{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a1 = sc.nextInt();
        int b1 = sc.nextInt();
        
        Calculator addition = (a,b)->(a+b);
        Calculator sub = (a,b)->(a-b);
        Calculator multi = (a,b)->(a*b);
        Calculator division = (a,b)->{
            try{
                return a/b;
            }catch(Exception e){
                System.out.println(e);
                return 0;
            }
            

            };
        System.out.println("The addition is:"+addition.operator(a1,b1));
        System.out.println("The subtraction is:"+sub.operator(a1,b1));
        System.out.println("The multiplication is:"+multi.operator(a1,b1));
        System.out.println("The division is:"+division.operator(a1,b1));
            
        sc.close();
        }
        
    }

