import java.util.Scanner;

public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" +prompt + ": ");
            retString = pipe.nextLine();
        }while(retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int result = 0;
        boolean valid = false;

        do
        {
            System.out.print("\n" +prompt + ": ");
            if(pipe.hasNextInt())
            {
                result = pipe.nextInt();
                pipe.nextLine();
                valid = true;
            }
            else
            {
                pipe.nextLine();
            }
        }while(!valid);

        return result;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double result = 0.0;
        boolean valid = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextDouble())
            {
                result = pipe.nextDouble();
                pipe.nextLine();
                valid = true;
            }
            else
            {
                pipe.nextLine();
            }
        }while(!valid);

        return result;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int result = 0;
        boolean valid = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextInt())
            {
                result = pipe.nextInt();
                pipe.nextLine();
                if(result >= low && result <= high)
                {
                    valid = true;
                }
            }
            else
            {
                pipe.nextLine();
            }
        }while(!valid);

        return result;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double result = 0.0;
        boolean valid = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextDouble())
            {
                result = pipe.nextDouble();
                pipe.nextLine();
                if(result >= low && result <= high)
                {
                    valid = true;
                }
            }
            else
            {
                pipe.nextLine();
            }
        }while(!valid);

        return result;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean valid = false;
        boolean result = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();
            if(response.equalsIgnoreCase("Y"))
            {
                result = true;
                valid = true;
            }
            else if(response.equalsIgnoreCase("N"))
            {
                result = false;
                valid = true;
            }
        }while(!valid);

        return result;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String result = "";
        boolean valid = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            result = pipe.nextLine();
            if(result.matches(regEx))
            {
                valid = true;
            }
        }while(!valid);

        return result;
    }

    public static void prettyHeader(String msg)
    {
        int totalWidth = 60;
        int msgLen = msg.length();
        int starsOnSides = 3;
        int availableSpace = totalWidth - (starsOnSides * 2);
        int spacesNeeded = availableSpace - msgLen;
        int leftSpaces = spacesNeeded / 2;
        int rightSpaces = spacesNeeded - leftSpaces;

        for(int i = 0; i < totalWidth; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < starsOnSides; i++)
        {
            System.out.print("*");
        }
        for(int i = 0; i < leftSpaces; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for(int i = 0; i < rightSpaces; i++)
        {
            System.out.print(" ");
        }
        for(int i = 0; i < starsOnSides; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        for(int i = 0; i < totalWidth; i++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}
