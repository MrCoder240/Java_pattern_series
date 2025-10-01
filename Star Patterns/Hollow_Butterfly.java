import java.util.Scanner;

public class Hollow_Butterfly 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (half of rows): ");
        int n = sc.nextInt();

        // Upper part
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= i; j++) 
            {
                if (j == 1 || j == i) 
                {
                    System.out.print("*");
                }
                else
                { 
                    System.out.print(" ");
                }
            }
            for (int k = 1; k <= 2 * (n - i); k++)
            {
                 System.out.print(" ");
            }
            for (int j = 1; j <= i; j++)
             {
                if (j == 1 || j == i) 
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

        // Lower part
        for (int i = n; i >= 1; i--) 
        {
            for (int j = 1; j <= i; j++)
             {
                if (j == 1 || j == i)
                {
                     System.out.print("*");
                }
                else
                 {
                    System.out.print(" ");
                 }
            }
            for (int k = 1; k <= 2 * (n - i); k++)
            {
                 System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) 
            {
                if (j == 1 || j == i)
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