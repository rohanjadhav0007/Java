import java.util.Scanner;
public class PalindromNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter any Number :- ");
		int no=sc.nextInt();
		int rem,rev=0,t;
		t=no;
		while(no>0) {
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
		}
		if(t==rev)
		System.out.println(t+" is Palindrom Number");
		else
			System.out.println(t+" Not is Palindrom Number");
	}

}