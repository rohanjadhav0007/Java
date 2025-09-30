import java.util.Scanner;
public class DigitsinNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter any Number :- ");
		int no=sc.nextInt();
		int count=0;
		while(no>0) {
			count++;
			no=no/10;
		}
		System.out.println("Digits in Number :- "+count);
	}

}