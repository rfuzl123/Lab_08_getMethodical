import java.util.Scanner;

void main() {
        Scanner in = new Scanner(System.in);

        String msg = SafeInput.getNonZeroLenString(in, "Message here: ");

        SafeInput.prettyHeader(msg);
}
