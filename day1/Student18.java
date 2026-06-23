package day1;

public class Student18 {
	    private int id;
	    private String name;
	    void setId(int id) {
	        this.id = id;
	    }
	    int getId() {
	        return id;
	    }
	    void setName(String name) {
	        this.name = name;
	    }
	    String getName() {
	        return name;
	    }
	    public static void main(String[] args) {
	        Student18 s = new Student18();
	        s.setId(1);
	        s.setName("Pradeepa");
	        System.out.println(s.getId());
	        System.out.println(s.getName());
	    }
}
