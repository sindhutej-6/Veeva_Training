import java.util.Scanner;

class Student {
    private int rollNumber;
    private String name;
    private double marks;

    Student(int rollNumber, String name, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("RollNo: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.printf("Marks: %.1f%n", marks);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rollNumber = scanner.nextInt();
        String name = scanner.next();
        double marks = scanner.nextDouble();

        Student student = new Student(rollNumber, name, marks);
        student.display();
        scanner.close();
    }
}
