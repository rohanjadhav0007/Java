import java.util.Scanner;
public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter any Number :- ");
		int n=sc.nextInt();
		int cnt=2;
		boolean isprime=true;
		while(cnt<=n/2) {
			if(n%cnt==0) {
				isprime=false;
				break;
			}
			cnt++;
		}
		if(isprime)
		System.out.println(n+" is Prime");
		else
			System.out.println(n+" is Not Prime");

	}

}
