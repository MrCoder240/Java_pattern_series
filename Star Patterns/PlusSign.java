import java.util.Scanner;

public class PlusSign
 {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd number for the size: ");
        int n = sc.nextInt();
        int mid = (n / 2) ; // Calculate the middle position

        for (int i = 1; i <= n; i++)
         {
            for (int j = 1; j <= n; j++)
             {
                // Print star for middle row or middle column
                if (i == mid || j == mid) 
                {
                    System.out.print("*");
                } else
                 {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}