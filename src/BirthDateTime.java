import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);

    int year = SafeInput.getRangedInt(in, "Enter birth year", 1950, 2015);
    int month = SafeInput.getRangedInt(in, "Enter birth month", 1, 12);

    int dayMax;

    switch(month) {
        case 2:
            dayMax = 29;
            break;

        case 4:
        case 6:
        case 9:
        case 11:
            dayMax = 30;
            break;

        default:
            dayMax = 31;
    }

    int day = SafeInput.getRangedInt(in, "Enter birth day", 1, dayMax);
    int hour = SafeInput.getRangedInt(in, "Enter birth hour", 1, 24);
    int minute = SafeInput.getRangedInt(in, "Enter birth minute", 1, 59);

    System.out.println("BD and Time:");
    System.out.println(month + "/" + day + "/" + year);
    System.out.println(hour + ":" + minute);
}
