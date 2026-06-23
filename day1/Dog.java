package day1;

public class Dog extends Animal {

    void bark() {
        System.out.println("Dog Bark");
    }

    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();
        d.bark();
    }
}