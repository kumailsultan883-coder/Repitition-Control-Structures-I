import java.util.Scanner;
public class PartC {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in); 
	
	System.out.print("Enter the no. of integers N: ");
	int N = input.nextInt();

	int i;
	int sum = 0;
	
	for (i=1; i<=N; i++) {
		sum = sum+i;
	}
	System.out.print("The sum of integers is: " + sum);
	
}
	}