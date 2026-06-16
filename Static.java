class Student{
    static int roll = 90;
   static void display(){
        System.out.println("hello");
    }
}
class Static{
    public static void main(String[] args){
        System.out.println(Student.roll);
        Student.display();
        
    }
}
