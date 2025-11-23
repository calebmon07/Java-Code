/*
 * Caleb Montgomery
 */
import java.util.Scanner;
public class Lab04 {

	public static void main(String[] args) {
		System.out.println("Welcome to the matrix bruv, lets get started.");
		Scanner keyboard = new Scanner(System.in);
		
		System.out.println("Enter your length for the first matrix");
		int lengthm1 = keyboard.nextInt(); // gathers data for matrice dimensions
		System.out.println("Enter your width for the first matrix");
		int widthm1 = keyboard.nextInt();
		
		int[][] matrix1 = new int[lengthm1][widthm1];
		for (int i = 0; i < lengthm1; i++) 
		{
			for (int j = 0; j < widthm1; j++)
			{
				System.out.println("Enter the value at " + i + " " + j + ": ");
				matrix1[i][j] = keyboard.nextInt();
				// System.out.println(matrix1[i][j]);
			}
		}
		System.out.println("Enter your length for the second matrix");
		int lengthm2 = keyboard.nextInt();// gathers data for matrice dimensions
		System.out.println("Enter your width for the second matrix");
		int widthm2 = keyboard.nextInt();
		
		if(lengthm1 != lengthm2 || widthm1 != widthm2) // if both matricie dimensions arent the same it will break
		{
			System.out.println("The dimensions for your matricies are not equivilent.");
			System.exit(0);
		}

		int[][] matrix2 = new int[lengthm2][widthm2];
		for (int i = 0; i < lengthm1; i++) 
		{
			for (int j = 0; j < widthm1; j++)
			{
				System.out.println("Enter the value at " + i + " " + j + ": "); // populate array 1 with values
				matrix2[i][j] = keyboard.nextInt();


			}
			
		}
		if(lengthm1 != lengthm2 || widthm1 != widthm2)
		{
			System.out.println("The dimensions for your matricies are not equivilent."); // populate array 2 with values
			System.exit(0);
		}
			for(int i = 0; i<lengthm1;i++)
			{
				for(int j = 0;j<widthm1;j++)
				{
				}
		}
			System.out.println("\nMatrix 1: ");
			for (int i = 0; i < lengthm1; i++)
			{
				for (int j = 0; j < widthm1; j++)
				{
					System.out.print(matrix1[i][j] + " ");
				}
				System.out.println();
				}
				System.out.println("\nMatrix 2: ");
				for (int i = 0; i < lengthm2; i++)
				{
					for (int j = 0; j < widthm2; j++)
					{
						System.out.print(matrix2[i][j] + " ");
					}
					System.out.println();
				
				
				
			}
		int [][] result = new int[lengthm1][widthm1]; 
		
		for (int i=0; i < lengthm1; i++)
		{
			for(int j=0; j < widthm1; j++)
			{
				result [i][j] = matrix1[i][j] + matrix2[i][j];// adds them both together
			}
		}
		System.out.println("\nThe addition of both of them is: ");
		for (int i = 0; i < lengthm1; i++)
		{
			for(int j= 0; j < widthm1; j++)
			{
				System.out.print(+result[i][j]+ " ");
			}
			System.out.println();
		}
		
		
		
		
	}
		

}

