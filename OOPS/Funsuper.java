class Shape{
    String color = "Red";

}
class Circle extends Shape{
     String color = "Blue";
     void display(){
        System.out.println("The color of circle is  "+color);
        System.out.println("The color of circle is  "+super.color);
     }
     
}
class Square extends Shape{
    
}



public class Funsuper {
    public static void main(String[] args) {
        Circle c = new Circle();
        c.display();
        
       
    }
}

