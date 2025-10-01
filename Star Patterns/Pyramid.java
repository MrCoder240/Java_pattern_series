import java.util.Scanner;

public class Pyramid 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++)
         {
            // Loop for leading spaces
            for (int j = 1; j <= n - i; j++) 
            {
                System.out.print(" ");
            }
            // Loop for stars (odd numbers: 1, 3, 5...)
            for (int k = 1; k <= 2 * i - 1; k++)
             {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}