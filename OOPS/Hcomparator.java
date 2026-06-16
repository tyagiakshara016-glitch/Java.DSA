import java.util.*;

class Student{

    String name;
    int roll;
    int id;
    int marks;
//cimparater = sorting as per own terms
Student(int id,int marks,String name){
     this.id = id;
     this.marks = marks;
     this.name = name;
}
public String toString(){
    return id+" "+name+" "+marks;
}
}
class MarksComparator implements Comparator<Student>{
    public int compare(Student s1 , Student s2){
        return s1.marks -  s2.marks;
    }
}

public class Hcomparator {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(10, 95, "Akshuu"));
         students.add(new Student(11, 96, "Ishu"));
          students.add(new Student(12, 97, "shivuu"));
           students.add(new Student(13, 98, "akshara"));

           Collections.sort(students,(s1,s2)->(s2.marks-s1.marks));
           System.out.println(students);
    }
}

