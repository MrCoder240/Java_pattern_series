import java.util.Scanner;

public class Right_Pascals_Triangle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the max number of stars in a row: ");
        int n = sc.nextInt();

        // Upper part
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= i; j++)
             {
                System.out.print("*");
            }
            System.out.println();
        }

        // Lower part
        for (int i = n - 1; i >= 1; i--)
         {
            for (int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}