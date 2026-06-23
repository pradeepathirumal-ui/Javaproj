package day1;
public class Person {
    void display() {
        System.out.println("Person Class");
    }
    public static void main(String[] args) {
        Faculty f = new Faculty();
        f.display();
        f.showFaculty();
    }
}
class Student20 extends Person {

    void showStudent() {
        System.out.println("Student Class");
    }
}
class Faculty extends Person {
    void showFaculty() {
        System.out.println("Faculty Class");
    }
}