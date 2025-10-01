import java.util.Scanner;

public class Cross 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd number for the size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++)
         {
            for (int j = 1; j <= n; j++) 
            {
                // Print star for main diagonal or anti-diagonal
                if (i == j || j == (n - i + 1)) 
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