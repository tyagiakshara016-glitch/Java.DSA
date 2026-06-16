class Printer{
    void printDocument(int noOfCopies){
        System.out.println("Printing : " + noOfCopies);
    }
    void printDocument(String message){
        System.out.println("a secret message : " + message);
    }
}
//task 2 over riding 
class Appliance{
    void turnOn(){
        System.out.println("Turning on");
    }
}

class Toaster extends Appliance{
    @Override
    void turnOn(){//redeffine turnOn method.......
       

    }
}
public class Overriding2 {
    public static void main(String[] args) {
        System.out.println("task 1 --------->");

        Printer p = new Printer();
        p.printDocument(5);
            p.printDocument("hello");
        

            
            Toaster t = new Toaster();
            t.turnOn();
    }
}

