class Animal{
    void eat(){
        System.out.println("Animal eats food");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}
//multilevel
 class Puppy extends Dog{
    void cute(){
        System.out.println("Puppy is too cute");
    }
 }
//hierarichical
class Cow extends Animal{
    void moos(){
        System.out.println("cow moos");
    }
}
public class Singleinheritance {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.sound();

        
        
        Puppy p = new Puppy();

        p.eat();
        p.sound();
        p.cute();
        Cow c = new Cow();
        c.eat();
    }
    
}

