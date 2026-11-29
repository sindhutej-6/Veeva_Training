import java.util.Scanner;
class Employee {
    private int employeeId;
    private String name;
    private double salary;
    Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId; this.name = name; this.salary = salary;
    }
    double getSalary() { return salary; }
    void setSalary(double salary) { if (salary >= 0) this.salary = salary; }
}
public class EncapsulatedEmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt(); String name = sc.next(); double oldSalary = sc.nextDouble();
        double newSalary = sc.nextDouble();
        Employee employee = new Employee(id, name, oldSalary);
        if (newSalary < 0) System.out.println("Invalid Salary");
        else employee.setSalary(newSalary);
        System.out.printf("%.2f%n", employee.getSalary());
    }
}
