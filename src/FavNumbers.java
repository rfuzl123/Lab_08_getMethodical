import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    int favInt = SafeInput.getInt(in, "Enter your favorite integer");
    double favDouble = SafeInput.getDouble(in, "Enter your favorite decimal number");

    System.out.println("Fav int: " + favInt);
    System.out.println("Fav double: " + favDouble);

}
