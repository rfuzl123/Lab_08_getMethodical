import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    String ssn;
    String mNumber;
    String menu;

    ssn = SafeInput.getRegExString(in,
            "Enter SSN (XXX-XX-XXXX)",
            "^\\d{3}-\\d{2}-\\d{4}$");

    mNumber = SafeInput.getRegExString(in,
            "Enter UC M number (M12345)",
            "^(M|m)\\d{5}$");

    menu = SafeInput.getRegExString(in,
            "Enter menu choice (O,S,V,Q)",
            "^[OoSsVvQq]$");

    System.out.println("SSN: " + ssn);
    System.out.println("M Number: " + mNumber);
    System.out.println("Menu Choice: " + menu);
}
