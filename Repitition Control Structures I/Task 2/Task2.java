import java.util.Scanner;
public class Task2 {
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);

	System.out.print("Enter an integer to get its factorial: ");
	int N = input.nextInt();
	
	int i = N;
	long fact=1;
	
	while (i >= 1){
	fact *= i;
	i--;
	}
System.out.println("Factorial of "+N + " is " + fact );
}
	}
	
	

	