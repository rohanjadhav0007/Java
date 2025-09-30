
public class Swipe {

	public static void main(String[] args) {
		int a,b,c;
		a=15;
		b=85;
		c=a;
		a=b;
		b=c;
		System.out.println("a :- "+a+" b :-"+b);
		
		a= a+b;
		b= a-b;
		a= a-b;
		System.out.println("a :- "+a+" b :-"+b);
	}

}
