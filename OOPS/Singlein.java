class Animal{
    void eat(){
        System.out.println("Animal eats food");
    }
}
class cow extends Animal{
    void sound(){
        System.out.println("Cow sounds");
    }
}

public class Singlein {
    public static void main(String[] args) {
        cow c =new cow();
        c.eat();
        c.sound();
    }
    
}

