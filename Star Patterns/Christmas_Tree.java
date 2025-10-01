import java.util.Scanner;

public class Christmas_Tree
{
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter height of the tree top: ");
        int height = sc.nextInt();
        int trunkHeight = height / 2;
        int trunkWidth = height / 2;
        
        // Tree Top
        for (int i = 1; i <= height; i++)
         {
            for (int j = 1; j <= height - i; j++) 
            {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++)
             {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // Tree Trunk
        for (int i = 1; i <= trunkHeight; i++)
         {
            for (int j = 1; j <= height - trunkWidth / 2 - 1; j++)
            {
                 System.out.print(" ");
            }
            for (int k = 1; k <= trunkWidth; k++)
            {
                 System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}