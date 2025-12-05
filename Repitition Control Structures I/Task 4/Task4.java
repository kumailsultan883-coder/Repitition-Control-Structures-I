import java.util.Scanner;
public class Task4 {
	public static void main(String[] args){

	Scanner input = new Scanner(System.in);

	System.out.print("Enter a squence of integers: ");

	int count = 0;
	
	while (true){
	int sequence = input.nextInt();
	
	if (sequence == 0){
	
		break;
		}
	count++;
	}
	System.out.println(count);
}
	}