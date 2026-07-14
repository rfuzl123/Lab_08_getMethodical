import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    double price;
    double total = 0;
    boolean moreItems = true;

    while(moreItems)
    {
        price = SafeInput.getRangedDouble(in,
                "Enter item price", .50, 10.00);

        total += price;

        moreItems = SafeInput.getYNConfirm(in,
                "Any other items?");
    }

    System.out.printf("\nTotal cost: $%.2f\n", total);
}
