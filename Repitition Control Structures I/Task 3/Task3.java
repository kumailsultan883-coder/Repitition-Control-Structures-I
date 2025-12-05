import java.util.Scanner;
public class Task3{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	
	System.out.print("How many numbers you want to enter: ");
	int N = input.nextInt();
	
	int count = 0;
	System.out.print("Enter the numbers: ");

	for (int i=0; i<N; i++){
	int num = input.nextInt();

	if (num == 0) {
	count++;
	}
	}
	System.out.println("The number of zeros are: " + count);
}
	}
	