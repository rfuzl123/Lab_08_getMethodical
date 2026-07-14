import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    String ssn = SafeInput.getRegExString(in, "Enter SSN", "^\\d{3}-\\d{2}-\\d{4}$");

    System.out.println("SSN: " + ssn);

}