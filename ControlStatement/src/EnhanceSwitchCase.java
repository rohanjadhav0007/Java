import java.util.Scanner;
public class EnhanceSwitchCase {
	public static void main(String[] args) {
		int n1, n2;
		Scanner sc=new Scanner(System.in);
		System.out.print("First Number :- ");
		n1=sc.nextInt();
		System.out.print("Second Number :- ");
		n2=sc.nextInt();
		char operator;
		System.out.print("Enter Operator :- ");
		operator=sc.next().charAt(0);
		String res=switch(operator) {
		case '+'->""+(n1+n2);
		case '-'->""+(n1-n2);
		case '*'->""+(n1*n2);
		case '/'->""+(n1/n2);
		default->"Incorrect Operator";
		};
		System.out.println("Result :- "+res);
	}
}
