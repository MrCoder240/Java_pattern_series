import java.util.Scanner;

public class Letter_A 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height (odd number >= 5): ");
        int n = sc.nextInt();
        int mid = n / 2 + 1;

        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= n; j++) 
            {
                if ((j == 1 || j == n) && i > 1 || i == mid || (i == 1 && j > 1 && j < n)) 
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