import java.util.Scanner;

public class Wave 
{
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of waves: ");
        int waves = sc.nextInt();

        for (int i = 1; i <= rows; i++)
         {
            for (int j = 1; j <= waves * (2 * rows - 2); j++)
             {
                int mod = j % (2 * rows - 2);
                if (mod == 0) 
                {
                    mod = 2 * rows - 2;
                }

                if (mod == i || mod == 2 * rows - i)
                 {
                    System.out.print("*");
                }
                 else
                  {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}