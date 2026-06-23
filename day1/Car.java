package day1;

public class Car {
	    String brand;
	    String model;
	    int price;
	    void display() {
	        System.out.println(brand);
	        System.out.println(model);
	        System.out.println(price);
	    }
	    public static void main(String[] args) {
	        Car c = new Car();
	        c.brand = "Toyota";
	        c.model = "Innova";
	        c.price = 2500000;
	        c.display();
	    }
	}


