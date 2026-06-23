package day1;

public class Student {
	
    int studentId;
    String studentName;
    String department;

    void display() {
        System.out.println(studentId);
        System.out.println(studentName);
        System.out.println(department);
    }

    public static void main(String[] args) {
    	
    	System.out.println("Student Details:");	

        Student s1 = new Student();

        s1.studentId = 141;
        s1.studentName = "Pradeepa";
        s1.department = "CSE";

        s1.display();
        
        Student s2 = new Student();

        s2.studentId = 142;
        s2.studentName = "Ramya";
        s2.department = "ECE";

        s2.display();
        
        Student s3 = new Student();

        s3.studentId = 143;
        s3.studentName = "Nithya";
        s3.department = "IT";

        s3.display();




    }
    
}
