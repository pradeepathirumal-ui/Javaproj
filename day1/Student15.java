package day1;
public class Student15 {
    int id;
    Student15(int id) {
        this.id = id;
    }
    void display() {
        System.out.println(id);
    }
    public static void main(String[] args) {
        Student15 s = new Student15(141);
        s.display();
    }
}