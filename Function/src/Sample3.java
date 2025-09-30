
public class Sample3 {
	int add(int n1,int n2) {
		return n1+n2;
	}
	boolean isPrime(int no) {
		int i=2;
		while(i<=Math.sqrt(no)) {
			if(no%i==0) {
				return false;
				
			}
			i++;
		}
		return true;
		
	}
	int rev(int no) {
		int rev=0,rem;
		while(no>0) {
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
		}
		return rev;
	}
	public static void main(String[] args) {
		//int n1=29,n2=71;
		Sample3 obj=new Sample3();
		//System.out.println("Adition :- "+obj.add(n1, n2));
		
		//if(obj.isPrime(23))
		//	System.out.println("Prime");
		//else 
		//	System.out.println("Not Prime");
		int n=352;
		if(n==obj.rev(n))
			System.out.println("Palindrom");
		else
			System.out.println(" Not Palindrom");
	}

}
