import java.util.Scanner;

public class Sample2 {
	void add(int a, int b) {
		int res=a+b;
		System.out.println("Addition of "+a+" and "+b+" = "+res);
	}
	void fac(int n) {
		int f=1;
		for(;n>=1;n--) {
			f=f*n;
		}
		System.out.println("Factorial :- "+f);
	}
	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.print("First Number :- ");
//		int n1=sc.nextInt();
//		System.out.print("Second Number :- ");
//		int n2=sc.nextInt();
		Sample2 obj=new Sample2();
//		obj.add(n1, n2);
		
		obj.fac(5);

	}

}
