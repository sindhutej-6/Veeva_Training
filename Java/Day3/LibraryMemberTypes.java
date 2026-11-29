import java.util.Scanner;
abstract class Member { abstract int getLoanLimit(); }
class StudentMember extends Member { int getLoanLimit() { return 3; } }
class FacultyMember extends Member { int getLoanLimit() { return 10; } }
public class LibraryMemberTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next(); int requested = sc.nextInt();
        Member member = type.equalsIgnoreCase("S") ? new StudentMember() : new FacultyMember();
        System.out.println(requested >= 0 && requested <= member.getLoanLimit() ? "Allowed" : "Denied");
    }
}
