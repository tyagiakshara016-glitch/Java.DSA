abstract class Shape{
    abstract void area();
}
class Circle extends Shape{
    void area(){
        System.out.println("Area of circle is : 3.14*r*r");
    }
}
class Rectangle extends Shape{
    void area(){
        System.out.println("Area of rectangle is : l*b");
    }
}

public class Abstract {
    public static void main(String[] args) {
        
    
    Circle c = new Circle();
    c.area();
    Rectangle r = new Rectangle();
    r.area();
}
}
