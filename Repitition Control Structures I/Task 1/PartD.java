import java.util.Scanner;
public class PartD {
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter the total integers to get sum of their cubes: ");
	int N = input.nextInt();

	int cubesSum = 0;

	for (int i=1; i<=N; i++){
	cubesSum += i*i*i;
	}
	System.out.println("The sum of the cubes of the given integers is: " + cubesSum);
}
	}