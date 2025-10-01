import java.util.Scanner;

public class ZigZag 
{
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows (multiple of 5): ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= n; j++) 
            {
                // Combines logic for diagonals in a repeating pattern
                if ((i + j) % 4 == 2 || (i - j) % 4 == 0)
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