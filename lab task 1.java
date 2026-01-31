// lab task 1
import java.util.Scanner;
class Student {
    int student_id;
    String student_name;
    float marks;

    void displayStudentDetails(Student s){
        System.out.println("name of the student is: " + s.student_name);
        System.out.println("id of the student is: " + s.student_id);
        System.out.println("the student's marks are: " + s.marks);

    }
}

public class Main{
    static void main(String[] arg){
        Student s1 = new Student();
        Student s2 = new Student();
        s1.student_id = 3982;
        s2.student_id = 2389;
        s1.student_name = "karen";
        s2.student_name = "kim";
        s1.marks = 28.6f;
        s2.marks = 58.6f;

        s1.displayStudentDetails(s1);
        System.out.println();
        s1.displayStudentDetails(s2);

    }
}