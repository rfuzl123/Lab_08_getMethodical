import java.util.Scanner;

public class SafeInput
{

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine();
        }
        while(retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int value = 0;
        boolean done = false;

        do
        {
            System.out.print(prompt + ": ");

            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("Invalid");
                pipe.nextLine();
            }

        } while(!done);

        return value;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double value = 0;
        boolean done = false;

        do
        {
            System.out.print(prompt + ": ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                System.out.println("Invalid");
                pipe.nextLine();
            }

        } while(!done);

        return value;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int value = 0;
        boolean done = false;

        do
        {
            value = getInt(pipe, prompt + " [" + low + " - " + high + "]");

            if(value >= low && value <= high)
            {
                done = true;
            }
            else
            {
                System.out.println("Must be between " + low + " and " + high + ".");
            }

        } while(!done);

        return value;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double value = 0;
        boolean done = false;

        do
        {
            value = getDouble(pipe, prompt + " [" + low + " - " + high + "]");

            if(value >= low && value <= high)
            {
                done = true;
            }
            else
            {
                System.out.println("Must be between " + low + " . " + high + ".");
            }

        } while(!done);

        return value;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String input;

        do
        {
            System.out.print(prompt + "Y or N");
            input = pipe.nextLine();

            if(input.equalsIgnoreCase("Y"))
            {
                return true;
            }
            else if(input.equalsIgnoreCase("N"))
            {
                return false;
            }

            System.out.println("enter y or n");

        } while(true);
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

            if(retString.matches(regEx))
            {
                return retString;
            }
            else
            {
                System.out.println("inavlid");
            }

        } while(true);
    }

    public static void prettyHeader(String msg)
    {
        for(int i = 0; i < 60; i++)
        {
            System.out.print("*");
        }

        System.out.println();

        int spaces = 54 - msg.length();
        int left = spaces / 2;
        int right = spaces - left;

        System.out.print("***");

        for(int i = 0; i < left; i++)
        {
            System.out.print(" ");
        }

        System.out.print(msg);

        for(int i = 0; i < right; i++)
        {
            System.out.print(" ");
        }

        System.out.println("***");

        for(int i = 0; i < 60; i++)
        {
            System.out.print("*");
        }

        System.out.println();
    }
}

