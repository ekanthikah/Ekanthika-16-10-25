import java.util.Scanner;
class Money
{
	public static void main(String [] args)
	{
		int myMoney=100;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the cost of the product:");
		int cost = sc.nextInt();
		if (cost<=100)
		{
			System.out.println("you have sufficient money.");
		}
		else
		{
			System.out.println("You don't have sufficient money.");
		}
		sc.close();
	}
}
	
		