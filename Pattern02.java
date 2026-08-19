import java.util.Scanner;
class Pattern02
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows and columns one by one : ");
		int rows=sc.nextInt();
		int columns=sc.nextInt();
		for(int i=1;i<=rows;i++)
		{
			for(int j=1;j<=columns;j++)
			{
				System.out.print(" "+i+" ");
			}
			System.out.println();
		}
	}
}
