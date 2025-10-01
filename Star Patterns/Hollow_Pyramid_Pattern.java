import java.util.Scanner;

public class Hollow_Pyramid_Pattern 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++)
         {
            // Print leading spaces
            for (int j = i; j < n; j++)
             {
                System.out.print(" ");
            }
            // Print stars and inner spaces
            for (int k = 1; k <= (2 * i - 1); k++)
             {
                // Print star for first or last element, or for the last row
                if (k == 1 || k == (2 * i - 1) || i == n) 
                {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}