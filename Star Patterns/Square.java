import java.util.Scanner;

public class Square 
{
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        // Outer loop to handle number of rows
        for (int i = 1; i <= n; i++) {
            // Inner loop to handle number of columns
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            // Go to the next line after each row
            System.out.println();
        }
        sc.close();
    }
}