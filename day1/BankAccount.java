package day1;

public class BankAccount {
    private double balance = 1000;
	    void deposit(double amount) {
	        balance = balance + amount;
	    }
	    void withdraw(double amount) {
	        balance = balance - amount;
	    }
	    void checkBalance() {
	        System.out.println(balance);
	    }
	    public static void main(String[] args) {
	        BankAccount b = new BankAccount();
	        b.deposit(500);
	        b.withdraw(200);
	        b.checkBalance();
	    }
}
