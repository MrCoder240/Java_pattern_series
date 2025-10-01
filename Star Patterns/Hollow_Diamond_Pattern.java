import java.util.Scanner;

public class Hollow_Diamond_Pattern 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows (half of diamond): ");
        int n = sc.nextInt();

        // Upper part
        for (int i = 1; i <= n; i++)
         {
            for (int j = 1; j <= n - i; j++)
             {
                System.out.print(" ");
            }
            System.out.print("*");
            if (i > 1) 
            {
                for (int k = 1; k <= 2 * i - 3; k++)
                 {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower part
        for (int i = n - 1; i >= 1; i--) 
        {
            for (int j = 1; j <= n - i; j++) 
            {
                System.out.print(" ");
            }
            System.out.print("*");
            if (i > 1) 
            {
                for (int k = 1; k <= 2 * i - 3; k++)
                 {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}