import java.util.Scanner;

public class Spiral 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd number for the size: ");
        int n = sc.nextInt();
        
        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < n; j++) 
            {
                // Find distance from center
                int x = Math.min(i, n - 1 - i);
                int y = Math.min(j, n - 1 - j);
                int min = Math.min(x, y);

                if (min % 2 == 0) 
                { // Even distance layers are stars
                    System.out.print("*");
                } 
                else 
                { // Odd distance layers are spaces
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}