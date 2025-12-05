import java.util.Scanner;
public class PartA {
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);

	System.out.print("Enter num A: ");
	int A = input.nextInt();

	System.out.print("Enter num B: ");
	int B = input.nextInt();
	int i;
	
	if (A < B) {
	
		for (i=A ; i<=B; i++) {
		System.out.println(i);
		}
		}
	else if (A > B) {
		for (i=A; i>=B; i--){
		System.out.println(i);
		}
		}
	
	
}
	}