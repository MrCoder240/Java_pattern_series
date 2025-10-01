import java.util.Scanner;

public class Left_Pascals_Triangle 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows (half of arrow): ");
        int n = sc.nextInt();

        // Upper Part
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int k = 1; k <= i; k++) System.out.print("*");
            System.out.println();
        }
        // Lower Part
        for (int i = n - 1; i >= 1; i--) 
        {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int k = 1; k <= i; k++) System.out.print("*");
            System.out.println();
        }
        sc.close();
    }
}