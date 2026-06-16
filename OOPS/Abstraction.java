
abstract class Animal{
    abstract void sound();

    public void sleep(){
        System.out.println("The animal sleep");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}

class Cat extends Animal{
    void sound(){
        System.out.println("cat meows");
    }
}

public class Abstraction {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.sleep();
        d.sound();

        Cat c = new Cat();
        c.sleep();
        c.sound();
    }
}