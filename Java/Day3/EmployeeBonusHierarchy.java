import java.util.Scanner;
class Employee {
    String name; double salary;
    Employee(String name, double salary) { this.name = name; this.salary = salary; }
    double calculateBonus() { return 0; }
}
class Manager extends Employee {
    Manager(String name, double salary) { super(name, salary); }
    double calculateBonus() { return salary * 0.20; }
}
class Developer extends Employee {
    Developer(String name, double salary) { super(name, salary); }
    double calculateBonus() { return salary * 0.15; }
}
public class EmployeeBonusHierarchy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next(), name = sc.next(); double salary = sc.nextDouble();
        Employee employee = type.equalsIgnoreCase("M") ? new Manager(name, salary) : new Developer(name, salary);
        System.out.println(employee.name);
        System.out.printf("%.2f%n", employee.calculateBonus());
    }
}
