import java.util.Scanner;
public class Task5 {
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);

	int largest=0;
	int numbers;
	System.out.print("Enter the squence to get the largest one: ");
	while (true) {
	numbers = input.nextInt();
	
	if (numbers == 0){

	break;
	}
	if (largest<numbers){
	largest = numbers;}
	}
	System.out.print(largest);
}
	}
	