package day1;
import java.util.Scanner;
public class SalaryAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        System.out.print("Enter salary: ");
        int salary[] = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            salary[i] = sc.nextInt();
            sum += salary[i];
        }
        int highest = salary[0], lowest = salary[0];
        for (int i = 0; i < n; i++) {
            if (salary[i] > highest)
                highest = salary[i];
            if (salary[i] < lowest)
                lowest = salary[i];
        }
        double avg = (double) sum / n;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (salary[i] > avg)
                count++;
        }
        System.out.println("Highest Salary = " + highest);
        System.out.println("Lowest Salary = " + lowest);
        System.out.println("Average Salary = " + avg);
        System.out.println("Employees above average = " + count);
    }
}
