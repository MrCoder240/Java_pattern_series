import java.util.Scanner;

public class Mirrored_Right_Triangle 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) 
        {
            // Loop to print leading spaces
            for (int j = 1; j <= n - i; j++) 
            {
                System.out.print(" ");
            }
            // Loop to print stars
            for (int k = 1; k <= i; k++) 
            {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}