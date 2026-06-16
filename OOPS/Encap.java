class Bankaccount{
   private int Balance;
   public void Deposit(int amount){
    if(amount>0){
        Balance += amount;
    }
        
        else{
        System.out.println("invalid choice");
    }  
   }
   public void Withdrawl(int amount){
    if(amount>0){
    Balance -= amount;
   }
   else if(amount>Balance){
        System.out.println("Invalid fund");
    }else{
    System.out.println("Invalid choice");
   }
}
   public int getBalance(){
    return Balance;
   }

}

public class Encap {
    public static void main(String[] args) {
        Bankaccount b = new Bankaccount();
       

        b.Deposit(5000);
         System.out.println(b.getBalance());
        
        b.Withdrawl(2000);
       
        
        System.out.println(b.getBalance());
    }
}
