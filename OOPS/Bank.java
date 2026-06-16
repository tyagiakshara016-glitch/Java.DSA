class Banking {
    long acNo;
    int accId;
    float depo;
    String accholder;
    int dob;

    public Banking(long N,String h ,float d,int I,int D ){
        accholder =  h;
        acNo = N;
        depo = d;
        accId = I;
        dob = D;
        
    }
    void display(){
        System.out.println("Customer is:" + accholder +"||DOB is "+ dob +"||acc no is"+ acNo +"||acc id is"+accId+"deposit amount is"+depo);
    }
}
public class Bank {
    public static void main(String[] args) {
     Banking b = new Banking(122,"akshu",2500,101,16_10_2008) ;  
    
    b.display();
    
}
}

