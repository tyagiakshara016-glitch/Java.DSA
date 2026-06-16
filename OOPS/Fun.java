class Student{
    String name;
    int roll;
    int marks;
}
class Main{
    public static void main(String[]args){
        Student s = new Student();
        s.name = "akshuu";
        s.roll = 17;
        s.marks = 20;
        System.out.println(s.name);
        System.out.println(s.marks);
        System.out.println(s.roll);

        Student s1 = new Student();
        s1.name = "Duggu";
        s1.roll = 18;
        s1.marks = 20;
         System.out.println(s1.name);
        System.out.println(s1.marks);
        System.out.println(s1.roll);
    }
}

