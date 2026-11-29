import java.util.Scanner;
interface Printable { void printDocument(String name); }
interface Scannable { void scanDocument(String name); }
class MultiFunctionPrinter implements Printable, Scannable {
    public void printDocument(String name) { System.out.println("Printing " + name); }
    public void scanDocument(String name) { System.out.println("Scanning " + name); }
}
public class MultipleInheritanceInterfaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first = sc.next(), second = sc.next();
        MultiFunctionPrinter machine = new MultiFunctionPrinter();
        Printable printer = machine; Scannable scanner = machine;
        printer.printDocument(first); scanner.scanDocument(second);
    }
}
