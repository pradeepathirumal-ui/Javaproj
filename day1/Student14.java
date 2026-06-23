package day1;

public class Student14 {
    int id;
    String name;
    Student14() {
        id = 141;
        name = "Manoj";
    }
    void display() {
        System.out.println(id);
        System.out.println(name);
    }
    public static void main(String[] args) {
        Student14 s = new Student14();
        s.display();
    }
}