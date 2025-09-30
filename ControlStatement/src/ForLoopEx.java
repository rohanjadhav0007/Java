import java.util.Scanner;
public class ForLoopEx {

	public static void main(String[] args) {
		// For(initialisation;condition;inc/dec)
		
//		for(int i=10;i>=1;i--) {
//			System.out.print(i+ " ");
//		}
		
		Scanner sc=new Scanner(System.in);
//		System.out.print("Enter any number :- ");
//		int n=sc.nextInt();
//		int f=1;
//		for(int i=1;i<=n;i++) {
//			f=f*i;
//			
//		}
//		System.out.print("Factorial :- "+f);
		
		
//		System.out.print("Enter any number :- ");
//		int no=sc.nextInt();
//		int rem,rev=0;
//		for(;no>0;) {
//			rem=no%10;
//			rev=rev*10+rem;
//			no=no/10;
//		} 
//		System.out.print("Reverse is :- "+rev);
		
		int f0=0,f1=1,f2,cnt=3;
		System.out.print(f0+" "+f1+" ");
		for(;cnt<=10;cnt++) {
			f2=f0+f1;
			System.out.print(f2+" ");
			f0=f1;
			f1=f2;
		}
	}
	

}
