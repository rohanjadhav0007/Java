import java.util.Scanner;
public class DoWhileLoop {

	public static void main(String[] args) {
		int n1,n2,res=0,choise;
		String option;
		do {
			Scanner sc=new Scanner(System.in);
			System.out.println("1 : Addition");
			System.out.println("2 : Subtraction");
			System.out.println("3 : Multiplication");
			System.out.println("4 : Division");
			System.out.println("Enter First Number := ");
			 n1 = sc.nextInt();
			System.out.println("Enter Second Number := ");
			 n2 = sc.nextInt();
			System.out.println("Enter choise := ");
			 choise = sc.nextInt();
			switch(choise) {
				case 1:res=n1+n2;
					break;
				case 2:res=n1-n2;
					break;
				case 3:res=n1*n2;
					break;
				case 4:res=n1/n2;
					break;
				default:System.out.println("Invalid Choise");
			}
			System.out.println("Result := "+res);
			System.out.println("Do you want to continue (yes/no) ");
			option=sc.next();
		}while(option.equals("yes"));
		System.out.println("Done....");

	}

}
