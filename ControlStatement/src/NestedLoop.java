
public class NestedLoop {

	public static void main(String[] args) {
//		int i=1,j;
//		while(i<=10) {
//			j=1;
//			while(j<=10);
//			System.out.print(i*j+" ");
//			j++;			
//		}
//		i++;
//		System.out.println();
		
		int n=1,i;
		boolean isPrime;
		while(n<=100) {
			isPrime=true;
			i=2;
			while(i<=Math.sqrt(n)) {
				if(n%i==0)
				{
					isPrime=false;
					break;
				}
				i++;
			}
			if(isPrime)
				System.out.print(n+" ");
			n++;
		}
	}

}
