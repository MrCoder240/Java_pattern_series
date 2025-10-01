import java.util.Scanner;

public class Diamond_In_Box 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd number for the size: ");
        int n = sc.nextInt();
        int mid = n / 2 + 1;

        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= n; j++)
             {
                // Print borders or the diamond shape inside
                if (i == 1 || i == n || j == 1 || j == n || Math.abs(mid - i) + Math.abs(mid - j) <= mid - 1)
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