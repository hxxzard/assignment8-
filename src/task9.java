
import java.util.Scanner;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Employee[] employees = new Employee[n];

        int sum = 0;

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int salary = sc.nextInt();

            employees[i] = new Employee(name, salary);
            sum += salary;
        }

        double average = (double) sum / n;

        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
    }
}
